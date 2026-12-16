/* SPDX-License-Identifier: AGPL-3.0-or-later */
package it.finanze.sanita.fse2.ms.iniclient.isolation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import io.opentelemetry.api.trace.Tracer;
import it.finanze.sanita.fse2.ms.iniclient.config.IniCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoDatabaseCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoPropertiesCFG;
import it.finanze.sanita.fse2.ms.iniclient.controller.impl.IniOperationCTL;
import it.finanze.sanita.fse2.ms.iniclient.dto.IniResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTPayloadDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateEdsPublishedRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.base.InputValidationException;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.IssuerETY;
import it.finanze.sanita.fse2.ms.iniclient.service.IAuditIniSrv;
import it.finanze.sanita.fse2.ms.iniclient.service.IIniInvocationMockedSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.IIniInvocationSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.IIssuerSRV;

/** Endpoint /ini-update-eds-published/{idDoc}: input validation and routing between INI and mock. */
@Tag("ISOLATION") @ActiveProfiles("ISOLATION")
@TestPropertySource(properties = "uar.client.mock-enable=false")
@SpringJUnitConfig(IniOperationCTL.class)
class IniEdsPublishedControllerIsolationTest {
    @Autowired IniOperationCTL controller;
    @MockitoBean IIniInvocationSRV real;
    @MockitoBean IIniInvocationMockedSRV simulated;
    @MockitoBean IIssuerSRV issuers;
    @MockitoBean IniCFG config;
    @MockitoBean IAuditIniSrv audits;
    @MockitoBean MongoDatabaseCFG mongo;
    @MockitoBean MongoPropertiesCFG props;
    @MockitoBean Tracer tracer;

    private UpdateEdsPublishedRequestDTO request(String value) {
        var token = new JWTPayloadDTO();
        token.setIss("issuer");
        var out = new UpdateEdsPublishedRequestDTO();
        out.setToken(token);
        out.setWorkflowInstanceId("workflow");
        out.setEdsPublished(value);
        return out;
    }

    private static IniResponseDTO outcome(boolean esito, String message) {
        var out = new IniResponseDTO();
        out.setEsito(esito);
        out.setMessage(message);
        return out;
    }

    /** 0 = INI reale, 1 = mock globale con issuer reale, 2 = issuer mockato, 3 = issuer non censito (mock). */
    @ParameterizedTest @ValueSource(ints = {0, 1, 2, 3})
    void routesBetweenIniAndMockAndReturnsTheOutcome(int mode) {
        when(config.isMockEnable()).thenReturn(mode > 0);
        if (mode == 1 || mode == 2) {
            var issuer = new IssuerETY(); issuer.setMock(mode == 2); issuer.setMockUar(false);
            when(issuers.findByIssuer("issuer")).thenReturn(issuer);
        }
        var request = request("TRUE");
        when(real.updateEdsPublished("idDoc", request)).thenReturn(outcome(false, "R221 rejected"));
        when(simulated.updateEdsPublished("idDoc", request)).thenReturn(outcome(true, null));

        var response = controller.updateEdsPublished("idDoc", request, null);

        if (mode >= 2) {
            verify(simulated).updateEdsPublished("idDoc", request);
            verify(real, never()).updateEdsPublished(any(), any());
            assertTrue(response.getEsito());
        } else {
            verify(real).updateEdsPublished("idDoc", request);
            verify(simulated, never()).updateEdsPublished(any(), any());
            // An INI rejection is an outcome, not an HTTP error
            assertFalse(response.getEsito());
            assertEquals("R221 rejected", response.getMessage());
        }
    }

    @Test
    void invalidInputIsRejectedWithoutCallingIni() {
        assertThrows(InputValidationException.class, () -> controller.updateEdsPublished("idDoc", request("true"), null));
        assertThrows(InputValidationException.class, () -> controller.updateEdsPublished("idDoc", request(null), null));
        assertThrows(InputValidationException.class, () -> controller.updateEdsPublished("", request("TRUE"), null));
        var noToken = request("TRUE");
        noToken.setToken(null);
        assertThrows(InputValidationException.class, () -> controller.updateEdsPublished("idDoc", noToken, null));
        verifyNoInteractions(real, simulated);
    }
}
