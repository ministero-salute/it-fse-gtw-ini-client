/* SPDX-License-Identifier: AGPL-3.0-or-later */
package it.finanze.sanita.fse2.ms.iniclient.isolation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import java.util.*;
import org.bson.Document;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import io.opentelemetry.api.trace.Tracer;
import it.finanze.sanita.fse2.ms.iniclient.config.IniCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.*;
import it.finanze.sanita.fse2.ms.iniclient.controller.impl.*;
import it.finanze.sanita.fse2.ms.iniclient.dto.*;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.*;
import it.finanze.sanita.fse2.ms.iniclient.enums.ProcessorOperationEnum;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.*;
import it.finanze.sanita.fse2.ms.iniclient.service.*;

/**
 * With mock UAR enabled the per-issuer rule can yield FALSE: checks that on replace the
 * per-issuer rule is never used and the replaced document's value is copied as is
 * (no slot when the replaced document had none or had an invalid value).
 */
@Tag("ISOLATION") @ActiveProfiles("ISOLATION")
@TestPropertySource(properties = "uar.client.mock-enable=true")
@SpringJUnitConfig({IniOperationCTL.class, IniOperation_V2CTL.class})
class IniReplaceEdsPublishedIsolationTest {
    @Autowired IniOperationCTL controller;
    @MockitoBean IIniInvocationSRV real;
    @MockitoBean IIniInvocationMockedSRV simulated;
    @MockitoBean IIssuerSRV issuers;
    @MockitoBean IniCFG config;
    @MockitoBean IAuditIniSrv audits;
    @MockitoBean MongoDatabaseCFG mongo;
    @MockitoBean MongoPropertiesCFG props;
    @MockitoBean Tracer tracer;

    @ParameterizedTest(name = "previous={0}, issuer mockUar={1} -> {2}")
    @CsvSource(nullValues = "NULL", value = {
            "TRUE,  true,  TRUE",
            "TRUE,  false, TRUE",
            "FALSE, true,  FALSE",
            "FALSE, false, FALSE",
            "NULL,  true,  NULL",
            "NULL,  false, NULL",
            "' true ', true, TRUE",
            "FOO,   true,  NULL",
            "FOO,   false, NULL"})
    void replaceCopiesReplacedDocumentValueAsIs(String previous, boolean issuerMockUar, String expected) {
        when(config.isMockEnable()).thenReturn(false);
        var issuer = new IssuerETY(); issuer.setMock(false); issuer.setMockUar(issuerMockUar);
        when(issuers.findByIssuer("issuer")).thenReturn(issuer);

        var entity = new IniEdsInvocationETY(); entity.setIssuer("issuer");
        entity.setMetadata(List.of(new Document("documentEntry", previous == null ? new Document()
                    : new Document("edsPublished", previous))));
        when(real.findByWII(eq("workflow"), eq(ProcessorOperationEnum.REPLACE), any())).thenReturn(entity);
        var ok = new IniResponseDTO(); ok.setEsito(true); ok.setMessage("accepted");
        when(real.publishOrReplaceOnIni(eq("workflow"), eq(ProcessorOperationEnum.REPLACE), same(entity), any())).thenReturn(ok);

        IniTraceResponseDTO response = controller.replace("workflow", null);

        assertTrue(response.getEsito());
        verify(real).publishOrReplaceOnIni("workflow", ProcessorOperationEnum.REPLACE, entity, expected);
        assertEquals(!"TRUE".equals(expected), response.getMockEds());
    }
}
