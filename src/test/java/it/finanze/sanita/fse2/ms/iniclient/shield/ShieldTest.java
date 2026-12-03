/*
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * 
 * Copyright (C) 2023 Ministero della Salute
 * 
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
 * 
 * You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package it.finanze.sanita.fse2.ms.iniclient.shield;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import java.util.List;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.mongodb.client.MongoClient;

import it.finanze.sanita.fse2.ms.iniclient.AbstractTest;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.IniClient;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldException;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.XDSFaultEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.XDSFaultTypeEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.AssertionResultDto;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT14Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2SubjectIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldAssertionEngine;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT14Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT17Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT19Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT22Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT25Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT27Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT30Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT32Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT36Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT38Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT14Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT17Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT19Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT22Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT25Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT27Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT30Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT32Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT36Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT38Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.ShieldMutationEngine;
import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import it.finanze.sanita.fse2.ms.iniclient.config.GovwayCfg;
import it.finanze.sanita.fse2.ms.iniclient.config.IniCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoDatabaseCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoPropertiesCFG;
import it.finanze.sanita.fse2.ms.iniclient.service.IConfigSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.ISecuritySRV;
import it.finanze.sanita.fse2.ms.iniclient.service.impl.AuditIniSrv;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.SamlHeaderBuilderUtility;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest(
	    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
	    properties = {
	        "spring.autoconfigure.exclude=" +
	        "org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration," +
	        "org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration",
	        "spring.data.mongodb.uri=mongodb://test:test@localhost:27017/test",
	        "ini.client.document-registry-service=https://fseservicetest.sanita.finanze.it/FSEInteroperabilitaWeb/DocumentRegistry_Service",
	        "audit-ini-enabled=false",
	        "otel.sdk.disabled=true",
	        "otel.traces.exporter=none",
	        "otel.metrics.exporter=none",
	        "otel.logs.exporter=none",
	        // PFC3: truststore con il certificato di firma di soap-request.xml
	        "ini.client.shield.truststore.path=test-store/shield-truststore.p12",
	        "ini.client.shield.truststore.password=changeit"
	    }
	)
	@ActiveProfiles(Constants.Profile.TEST)
	class ShieldTest extends AbstractTest {

	    @MockitoBean
	    private MongoClient mongoClient;

	    @MockitoBean
	    private MongoTemplate mongoTemplate;

	    @MockitoBean
	    private MongoDatabaseCFG mongoDatabaseCFG;

	    @MockitoBean
	    private MongoPropertiesCFG mongoPropertiesCFG;

	    @MockitoBean
	    private IniCFG iniCFG;

	    @MockitoBean
	    private SamlHeaderBuilderUtility samlHeaderBuilderUtility;

	    @MockitoBean
	    private ISecuritySRV securitySRV;

	    @MockitoBean
	    private AuditIniSrv auditIniSrv;

	    @MockitoBean
	    private IConfigSRV configSRV;

	    @MockitoBean
	    private GovwayCfg govwayCfg;

	    @Autowired
	    private ShieldMutationEngine sme;

	    @Autowired
	    private IniClient client;

	    @Autowired
	    private ShieldAssertionEngine shieldAssertionEngine;

	    @Autowired
	    private org.springframework.context.ApplicationContext applicationContext;

	    /** Cartella dove vengono salvati i messaggi avvelenati del test in corso. */
	    private static final java.nio.file.Path POISON_DUMP_DIR = java.nio.file.Path.of("target", "shield-poison");

	    /**
	     * Al termine di ogni test cancella i messaggi avvelenati salvati, per non lasciare file.
	     * Per conservarli e confrontarli con l'originale: {@code -Dshield.poison.keep=true}.
	     */
	    @AfterEach
	    void deletePoisonedMessages() throws java.io.IOException {
	        if (Boolean.getBoolean("shield.poison.keep") || !java.nio.file.Files.exists(POISON_DUMP_DIR)) {
	            return;
	        }
	        try (java.util.stream.Stream<java.nio.file.Path> files = java.nio.file.Files.walk(POISON_DUMP_DIR)) {
	            for (java.nio.file.Path file : files.sorted(java.util.Comparator.reverseOrder()).toList()) {
	                java.nio.file.Files.deleteIfExists(file);
	            }
	        }
	    }

	    @BeforeEach
	    void setup() {
	        Mockito.when(iniCFG.isEnableSSL()).thenReturn(Boolean.FALSE);
	        Mockito.when(govwayCfg.getGovwayUrl()).thenReturn(null);
	    }
	    
	    @Test
	    @DisplayName("happyPath")
	    void happyPath() throws JsonMappingException, JsonProcessingException {

	        SOAPPart doc = getOriginalDocument();

	        RuntimeException ex = assertThrows(
	                RuntimeException.class,
	                () -> client.sendRawData(doc)
	        );

	        assertTrue(
	                ExceptionUtils.indexOfThrowable(
	                        ex,
	                        java.net.ConnectException.class) >= 0
	        );
	    }
	    


    @Test
    @DisplayName("PST4 Attack")
    void pst4Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PST4);
        checkShield(poisonedClones, XDSFaultEnum.PST4);
    }

    @Test
    @DisplayName("PIT1 Attack")
    void pit1Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT1);
        checkShield(poisonedClones, XDSFaultEnum.PIT1);
    }

    @Test
    @DisplayName("PIT2 Attack")
    void pit2Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT2);
        checkShield(poisonedClones, XDSFaultEnum.PIT2);
    }

    @Test
    @DisplayName("PIT3 Attack")
    void pit3Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT3);
        checkShield(poisonedClones, XDSFaultEnum.PIT3);
    }

    @Test
    @DisplayName("PIT4 Attack")
    void pit4Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT4);
        checkShield(poisonedClones, XDSFaultEnum.PIT4);
    }

    @Test
    @DisplayName("PIT5 Attack")
    void pit5Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT5);
        checkShield(poisonedClones, XDSFaultEnum.PIT5);
    }

    @Test
    @DisplayName("PIT6 Attack")
    void pit6Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT6);
        checkShield(poisonedClones, XDSFaultEnum.PIT6);
    }

    @Test
    @DisplayName("PIT7 Attack")
    void pit7Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT7);
        checkShield(poisonedClones, XDSFaultEnum.PIT7);
    }

    @Test
    @DisplayName("PIT8 Attack")
    void pit8Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT8);
        checkShield(poisonedClones, XDSFaultEnum.PIT8);
    }

    @Test
    @DisplayName("PIT10 Attack")
    void pit10Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT10);
        checkShield(poisonedClones, XDSFaultEnum.PIT10);
    }

    @Test
    @DisplayName("PIT11 Attack")
    void pit11Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT11);
        checkShield(poisonedClones, XDSFaultEnum.PIT11);
    }

    @Test
    @DisplayName("PIT12 Attack")
    void pit12Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT12);
        checkShield(poisonedClones, XDSFaultEnum.PIT12);
    }

    @Test
    @DisplayName("PIT13 Attack")
    void pit13Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT13);
        checkShield(poisonedClones, XDSFaultEnum.PIT13);
    }

    @Test
    @DisplayName("PIT14 Attack")
    void pit14Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT14);
        checkShield(poisonedClones, XDSFaultEnum.PIT14);
    }

    @Test
    @DisplayName("PIT14 subject-id absent is delegated to PIT2")
    void pit14SubjectIdAbsent() throws Exception {
        SOAPPart withoutSubjectId = applicationContext.getBean(PIT2SubjectIdPoison.class).mutate(getOriginalDocument());
        AssertionResultDto pit14 = applicationContext.getBean(PIT14Assertion.class).evaluate(withoutSubjectId);
        assertTrue(pit14.getOutput(), "PIT14: l'assenza del subject-id non deve far scattare la regola");
        ShieldException shieldException = assertThrows(
                ShieldException.class,
                () -> shieldAssertionEngine.evaluate(withoutSubjectId, XDSFaultEnum.PIT2));
        assertEquals(XDSFaultEnum.PIT2, shieldException.getFault());
    }

    @Test
    @DisplayName("PIT15 Attack")
    void pit15Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT15);
        checkShield(poisonedClones, XDSFaultEnum.PIT15);
    }

    @Test
    @DisplayName("PIT16 Attack")
    void pit16Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT16);
        checkShield(poisonedClones, XDSFaultEnum.PIT16);
    }

    @Test
    @DisplayName("PIT17 Attack")
    void pit17Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT17);
        checkShield(poisonedClones, XDSFaultEnum.PIT17);
    }

    @Test
    @DisplayName("PIT18 Attack")
    void pit18Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT18);
        checkShield(poisonedClones, XDSFaultEnum.PIT18);
    }

    @Test
    @DisplayName("PIT19 Attack")
    void pit19Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT19);
        checkShield(poisonedClones, XDSFaultEnum.PIT19);
    }

    @Test
    @DisplayName("PIT20 Attack")
    void pit20Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT20);
        checkShield(poisonedClones, XDSFaultEnum.PIT20);
    }

    @Test
    @DisplayName("PIT21 Attack")
    void pit21Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT21);
        checkShield(poisonedClones, XDSFaultEnum.PIT21);
    }

    @Test
    @DisplayName("PIT22 Attack")
    void pit22Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT22);
        checkShield(poisonedClones, XDSFaultEnum.PIT22);
    }

    @Test
    @DisplayName("PIT23 Attack")
    void pit23Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT23);
        checkShield(poisonedClones, XDSFaultEnum.PIT23);
    }

    @Test
    @DisplayName("PIT24 Attack")
    void pit24Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT24);
        checkShield(poisonedClones, XDSFaultEnum.PIT24);
    }

    @Test
    @DisplayName("PIT25 Attack")
    void pit25Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT25);
        checkShield(poisonedClones, XDSFaultEnum.PIT25);
    }

    @Test
    @DisplayName("PIT26 Attack")
    void pit26Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT26);
        checkShield(poisonedClones, XDSFaultEnum.PIT26);
    }

    @Test
    @DisplayName("PIT27 Attack")
    void pit27Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT27);
        checkShield(poisonedClones, XDSFaultEnum.PIT27);
    }

    @Test
    @DisplayName("PIT28 Attack")
    void pit28Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT28);
        checkShield(poisonedClones, XDSFaultEnum.PIT28);
    }

    @Test
    @DisplayName("PIT30 Attack")
    void pit30Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT30);
        checkShield(poisonedClones, XDSFaultEnum.PIT30);
    }

    @Test
    @DisplayName("PIT31 Attack")
    void pit31Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT31);
        checkShield(poisonedClones, XDSFaultEnum.PIT31);
    }

    @Test
    @DisplayName("PIT32 Attack")
    void pit32Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT32);
        checkShield(poisonedClones, XDSFaultEnum.PIT32);
    }

    @Test
    @DisplayName("PIT33 Attack")
    void pit33Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT33);
        checkShield(poisonedClones, XDSFaultEnum.PIT33);
    }

    @Test
    @DisplayName("PIT34 Attack")
    void pit34Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT34);
        checkShield(poisonedClones, XDSFaultEnum.PIT34);
    }

    @Test
    @DisplayName("PIT35 Attack")
    void pit35Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT35);
        checkShield(poisonedClones, XDSFaultEnum.PIT35);
    }

    @Test
    @DisplayName("PIT36 Attack")
    void pit36Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT36);
        checkShield(poisonedClones, XDSFaultEnum.PIT36);
    }

    @Test
    @DisplayName("PIT37 Attack")
    void pit37Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT37);
        checkShield(poisonedClones, XDSFaultEnum.PIT37);
    }

    @Test
    @DisplayName("PIT38 Attack")
    void pit38Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT38);
        checkShield(poisonedClones, XDSFaultEnum.PIT38);
    }

    @Test
    @DisplayName("PIT45 Attack")
    void pit45Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT45);
        checkShield(poisonedClones, XDSFaultEnum.PIT45);
    }

    @Test
    @DisplayName("PIT51 Attack")
    void pit51Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT51);
        checkShield(poisonedClones, XDSFaultEnum.PIT51);
    }

    @Test
    @DisplayName("PME1 Attack")
    void pme1Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PME1);
        checkShield(poisonedClones, XDSFaultEnum.PME1);
    }

    @Test
    @DisplayName("PFA7 Attack")
    void pfa7Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFA7);
        checkShield(poisonedClones, XDSFaultEnum.PFA7);
    }

    @Test
    @DisplayName("PFA8 Attack")
    void pfa8Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFA8);
        checkShield(poisonedClones, XDSFaultEnum.PFA8);
    }

    @Test
    @DisplayName("PFA15 Attack")
    void pfa15Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFA15);
        checkShield(poisonedClones, XDSFaultEnum.PFA15);
    }

    @Test
    @DisplayName("PFC3 Attack")
    void pfc3Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFC3);
        checkShield(poisonedClones, XDSFaultEnum.PFC3);
    }

    @Test
    @DisplayName("PFC4 Attack")
    void pfc4Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFC4);
        checkShield(poisonedClones, XDSFaultEnum.PFC4);
    }

    @Test
    @DisplayName("PFC5 Attack")
    void pfc5Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFC5);
        checkShield(poisonedClones, XDSFaultEnum.PFC5);
    }

    @Test
    @DisplayName("PFC6 Attack")
    void pfc6Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFC6);
        checkShield(poisonedClones, XDSFaultEnum.PFC6);
    }

    @Test
    @DisplayName("R3 Attack")
    void r3Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R3);
        checkShield(poisonedClones, XDSFaultEnum.R3);
    }

    @Test
    @DisplayName("R4 Attack")
    void r4Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R4);
        checkShield(poisonedClones, XDSFaultEnum.R4);
    }

    @Test
    @DisplayName("R5 Attack")
    void r5Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R5);
        checkShield(poisonedClones, XDSFaultEnum.R5);
    }

    @Test
    @DisplayName("R7 Attack")
    void r7Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R7);
        checkShield(poisonedClones, XDSFaultEnum.R7);
    }

    @Test
    @DisplayName("R8 Attack")
    void r8Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R8);
        checkShield(poisonedClones, XDSFaultEnum.R8);
    }

    @Test
    @DisplayName("R10 Attack")
    void r10Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R10);
        checkShield(poisonedClones, XDSFaultEnum.R10);
    }

    @Test
    @DisplayName("R11 Attack")
    void r11Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R11);
        checkShield(poisonedClones, XDSFaultEnum.R11);
    }

    @Test
    @DisplayName("R12 Attack")
    void r12Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R12);
        checkShield(poisonedClones, XDSFaultEnum.R12);
    }

    @Test
    @DisplayName("R13 Attack")
    void r13Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R13);
        checkShield(poisonedClones, XDSFaultEnum.R13);
    }

    @Test
    @DisplayName("R14 Attack")
    void r14Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R14);
        checkShield(poisonedClones, XDSFaultEnum.R14);
    }

    @Test
    @DisplayName("R15 Attack")
    void r15Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R15);
        checkShield(poisonedClones, XDSFaultEnum.R15);
    }

    @Test
    @DisplayName("R16 Attack")
    void r16Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R16);
        checkShield(poisonedClones, XDSFaultEnum.R16);
    }

    @Test
    @DisplayName("R17 Attack")
    void r17Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R17);
        checkShield(poisonedClones, XDSFaultEnum.R17);
    }

    @Test
    @DisplayName("R18 Attack")
    void r18Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R18);
        checkShield(poisonedClones, XDSFaultEnum.R18);
    }

    @Test
    @DisplayName("R19 Attack")
    void r19Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R19);
        checkShield(poisonedClones, XDSFaultEnum.R19);
    }

    @Test
    @DisplayName("R20 Attack")
    void r20Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R20);
        checkShield(poisonedClones, XDSFaultEnum.R20);
    }

    @Test
    @DisplayName("R22 Attack")
    void r22Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R22);
        checkShield(poisonedClones, XDSFaultEnum.R22);
    }

    @Test
    @DisplayName("R23 Attack")
    void r23Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R23);
        checkShield(poisonedClones, XDSFaultEnum.R23);
    }

    @Test
    @DisplayName("R25 Attack")
    void r25Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R25);
        checkShield(poisonedClones, XDSFaultEnum.R25);
    }

    @Test
    @DisplayName("R26 Attack")
    void r26Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R26);
        checkShield(poisonedClones, XDSFaultEnum.R26);
    }

    @Test
    @DisplayName("R28 Attack")
    void r28Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R28);
        checkShield(poisonedClones, XDSFaultEnum.R28);
    }

    @Test
    @DisplayName("R29 Attack")
    void r29Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R29);
        checkShield(poisonedClones, XDSFaultEnum.R29);
    }

    @Test
    @DisplayName("R30 Attack")
    void r30Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R30);
        checkShield(poisonedClones, XDSFaultEnum.R30);
    }

    @Test
    @DisplayName("R31 Attack")
    void r31Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R31);
        checkShield(poisonedClones, XDSFaultEnum.R31);
    }

    @Test
    @DisplayName("R32 Attack")
    void r32Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R32);
        checkShield(poisonedClones, XDSFaultEnum.R32);
    }

    @Test
    @DisplayName("R34 Attack")
    void r34Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R34);
        checkShield(poisonedClones, XDSFaultEnum.R34);
    }

    @Test
    @DisplayName("R35 Attack")
    void r35Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R35);
        checkShield(poisonedClones, XDSFaultEnum.R35);
    }

    @Test
    @DisplayName("R36 Attack")
    void r36Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R36);
        checkShield(poisonedClones, XDSFaultEnum.R36);
    }

    @Test
    @DisplayName("R38 Attack")
    void r38Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R38);
        checkShield(poisonedClones, XDSFaultEnum.R38);
    }

    @Test
    @DisplayName("R39 Attack")
    void r39Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R39);
        checkShield(poisonedClones, XDSFaultEnum.R39);
    }

    @Test
    @DisplayName("R40 Attack")
    void r40Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R40);
        checkShield(poisonedClones, XDSFaultEnum.R40);
    }

    @Test
    @DisplayName("R41 Attack")
    void r41Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R41);
        checkShield(poisonedClones, XDSFaultEnum.R41);
    }

    @Test
    @DisplayName("R43 Attack")
    void r43Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R43);
        checkShield(poisonedClones, XDSFaultEnum.R43);
    }

    @Test
    @DisplayName("R44 Attack")
    void r44Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R44);
        checkShield(poisonedClones, XDSFaultEnum.R44);
    }

    @Test
    @DisplayName("R45 Attack")
    void r45Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R45);
        checkShield(poisonedClones, XDSFaultEnum.R45);
    }

    @Test
    @DisplayName("R46 Attack")
    void r46Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R46);
        checkShield(poisonedClones, XDSFaultEnum.R46);
    }

    @Test
    @DisplayName("R48 Attack")
    void r48Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R48);
        checkShield(poisonedClones, XDSFaultEnum.R48);
    }

    @Test
    @DisplayName("PIT49 Attack")
    void r49Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R49);
        checkShield(poisonedClones, XDSFaultEnum.R49);
    }

    @Test
    @DisplayName("R50 Attack")
    void r50Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R50);
        checkShield(poisonedClones, XDSFaultEnum.R50);
    }

    @Test
    @DisplayName("R51 Attack")
    void r51Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R51);
        checkShield(poisonedClones, XDSFaultEnum.R51);
    }

    @Test
    @DisplayName("R53 Attack")
    void r53Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R53);
        checkShield(poisonedClones, XDSFaultEnum.R53);
    }

    @Test
    @DisplayName("R54 Attack")
    void r54Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R54);
        checkShield(poisonedClones, XDSFaultEnum.R54);
    }

    @Test
    @DisplayName("R55 Attack")
    void r55Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R55);
        checkShield(poisonedClones, XDSFaultEnum.R55);
    }

    @Test
    @DisplayName("R56 Attack")
    void r56Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R56);
        checkShield(poisonedClones, XDSFaultEnum.R56);
    }

    @Test
    @DisplayName("R58 Attack")
    void r58Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R58);
        checkShield(poisonedClones, XDSFaultEnum.R58);
    }

    @Test
    @DisplayName("R59 Attack")
    void r59Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R59);
        checkShield(poisonedClones, XDSFaultEnum.R59);
    }

    @Test
    @DisplayName("R60 Attack")
    void r60Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R60);
        checkShield(poisonedClones, XDSFaultEnum.R60);
    }

    @Test
    @DisplayName("R63 Attack")
    void r63Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R63);
        checkShield(poisonedClones, XDSFaultEnum.R63);
    }

    @Test
    @DisplayName("R64 Attack")
    void r64Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R64);
        checkShield(poisonedClones, XDSFaultEnum.R64);
    }

    @Test
    @DisplayName("R65 Attack")
    void r65Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R65);
        checkShield(poisonedClones, XDSFaultEnum.R65);
    }

    @Test
    @DisplayName("R66 Attack")
    void r66Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R66);
        checkShield(poisonedClones, XDSFaultEnum.R66);
    }

    @Test
    @DisplayName("R67 Attack")
    void r67Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R67);
        checkShield(poisonedClones, XDSFaultEnum.R67);
    }

    @Test
    @DisplayName("R68 Attack")
    void r68Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R68);
        checkShield(poisonedClones, XDSFaultEnum.R68);
    }

    @Test
    @DisplayName("R69 Attack")
    void r69Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R69);
        checkShield(poisonedClones, XDSFaultEnum.R69);
    }

    @Test
    @DisplayName("R71 Attack")
    void r71Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R71);
        checkShield(poisonedClones, XDSFaultEnum.R71);
    }

    @Test
    @DisplayName("R72 Attack")
    void r72Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R72);
        checkShield(poisonedClones, XDSFaultEnum.R72);
    }

    @Test
    @DisplayName("R73 Attack")
    void r73Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R73);
        checkShield(poisonedClones, XDSFaultEnum.R73);
    }

    @Test
    @DisplayName("R74 Attack")
    void r74Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R74);
        checkShield(poisonedClones, XDSFaultEnum.R74);
    }

    @Test
    @DisplayName("R75 Attack")
    void r75Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R75);
        checkShield(poisonedClones, XDSFaultEnum.R75);
    }

    @Test
    @DisplayName("R76 Attack")
    void r76Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R76);
        checkShield(poisonedClones, XDSFaultEnum.R76);
    }

    @Test
    @DisplayName("R78 Attack")
    void r78Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R78);
        checkShield(poisonedClones, XDSFaultEnum.R78);
    }

    @Test
    @DisplayName("R79 Attack")
    void r79Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R79);
        checkShield(poisonedClones, XDSFaultEnum.R79);
    }

    @Test
    @DisplayName("R80 Attack")
    void r80Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R80);
        checkShield(poisonedClones, XDSFaultEnum.R80);
    }

    @Test
    @DisplayName("R81 Attack")
    void r81Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R81);
        checkShield(poisonedClones, XDSFaultEnum.R81);
    }

    @Test
    @DisplayName("R82 Attack")
    void r82Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R82);
        checkShield(poisonedClones, XDSFaultEnum.R82);
    }

    @Test
    @DisplayName("R83 Attack")
    void r83Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R83);
        checkShield(poisonedClones, XDSFaultEnum.R83);
    }

    @Test
    @DisplayName("R84 Attack")
    void r84Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R84);
        checkShield(poisonedClones, XDSFaultEnum.R84);
    }

    @Test
    @DisplayName("R85 Attack")
    void r85Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R85);
        checkShield(poisonedClones, XDSFaultEnum.R85);
    }

    @Test
    @DisplayName("R86 Attack")
    void r86Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R86);
        checkShield(poisonedClones, XDSFaultEnum.R86);
    }

    @Test
    @DisplayName("R87 Attack")
    void r87Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R87);
        checkShield(poisonedClones, XDSFaultEnum.R87);
    }

    @Test
    @DisplayName("R89 Attack")
    void r89Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R89);
        checkShield(poisonedClones, XDSFaultEnum.R89);
    }

    @Test
    @DisplayName("R90 Attack")
    void r90Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R90);
        checkShield(poisonedClones, XDSFaultEnum.R90);
    }

    @Test
    @DisplayName("R91 Attack")
    void r91Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R91);
        checkShield(poisonedClones, XDSFaultEnum.R91);
    }

    @Test
    @DisplayName("R92 Attack")
    void r92Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R92);
        checkShield(poisonedClones, XDSFaultEnum.R92);
    }

    @Test
    @DisplayName("R94 Attack")
    void r94Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R94);
        checkShield(poisonedClones, XDSFaultEnum.R94);
    }

    @Test
    @DisplayName("R95 Attack")
    void r95Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R95);
        checkShield(poisonedClones, XDSFaultEnum.R95);
    }

    @Test
    @DisplayName("R96 Attack")
    void r96Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R96);
        checkShield(poisonedClones, XDSFaultEnum.R96);
    }

    @Test
    @DisplayName("R98 Attack")
    void r98Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R98);
        checkShield(poisonedClones, XDSFaultEnum.R98);
    }

    @Test
    @DisplayName("R99 Attack")
    void r99Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R99);
        checkShield(poisonedClones, XDSFaultEnum.R99);
    }

    @Test
    @DisplayName("R101 Attack")
    void r101Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R101);
        checkShield(poisonedClones, XDSFaultEnum.R101);
    }

    @Test
    @DisplayName("R102 Attack")
    void r102Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R102);
        checkShield(poisonedClones, XDSFaultEnum.R102);
    }

    @Test
    @DisplayName("R103 Attack")
    void r103Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R103);
        checkShield(poisonedClones, XDSFaultEnum.R103);
    }

    @Test
    @DisplayName("R104 Attack")
    void r104Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R104);
        checkShield(poisonedClones, XDSFaultEnum.R104);
    }

    @Test
    @DisplayName("R105 Attack")
    void r105Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R105);
        checkShield(poisonedClones, XDSFaultEnum.R105);
    }

    @Test
    @DisplayName("R107 Attack")
    void r107Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R107);
        checkShield(poisonedClones, XDSFaultEnum.R107);
    }

    @Test
    @DisplayName("R108 Attack")
    void r108Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R108);
        checkShield(poisonedClones, XDSFaultEnum.R108);
    }

    @Test
    @DisplayName("R109 Attack")
    void r109Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R109);
        checkShield(poisonedClones, XDSFaultEnum.R109);
    }

    @Test
    @DisplayName("R110 Attack")
    void r110Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R110);
        checkShield(poisonedClones, XDSFaultEnum.R110);
    }

    @Test
    @DisplayName("R111 Attack")
    void r111Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R111);
        checkShield(poisonedClones, XDSFaultEnum.R111);
    }

    @Test
    @DisplayName("R113 Attack")
    void r113Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R113);
        checkShield(poisonedClones, XDSFaultEnum.R113);
    }

    @Test
    @DisplayName("R114 Attack")
    void r114Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R114);
        checkShield(poisonedClones, XDSFaultEnum.R114);
    }

    @Test
    @DisplayName("R115 Attack")
    void r115Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R115);
        checkShield(poisonedClones, XDSFaultEnum.R115);
    }

    @Test
    @DisplayName("R116 Attack")
    void r116Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R116);
        checkShield(poisonedClones, XDSFaultEnum.R116);
    }

    @Test
    @DisplayName("R117 Attack")
    void r117Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R117);
        checkShield(poisonedClones, XDSFaultEnum.R117);
    }

    @Test
    @DisplayName("R118 Attack")
    void r118Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R118);
        checkShield(poisonedClones, XDSFaultEnum.R118);
    }

    @Test
    @DisplayName("R119 Attack")
    void r119Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R119);
        checkShield(poisonedClones, XDSFaultEnum.R119);
    }

    @Test
    @DisplayName("R148 Attack")
    void r148Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R148);
        checkShield(poisonedClones, XDSFaultEnum.R148);
    }

    @Test
    @DisplayName("R150 Attack")
    void r150Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R150);
        checkShield(poisonedClones, XDSFaultEnum.R150);
    }

    @Test
    @DisplayName("R153 Attack")
    void r153Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R153);
        checkShield(poisonedClones, XDSFaultEnum.R153);
    }

    @Test
    @DisplayName("R154 Attack")
    void r154Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R154);
        checkShield(poisonedClones, XDSFaultEnum.R154);
    }

    @Test
    @DisplayName("R158 Attack")
    void r158Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R158);
        checkShield(poisonedClones, XDSFaultEnum.R158);
    }

    @Test
    @DisplayName("R160 Attack")
    void r160Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R160);
        checkShield(poisonedClones, XDSFaultEnum.R160);
    }

    @Test
    @DisplayName("R162 Attack")
    void r162Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R162);
        checkShield(poisonedClones, XDSFaultEnum.R162);
    }

    @Test
    @DisplayName("R163 Attack")
    void r163Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R163);
        checkShield(poisonedClones, XDSFaultEnum.R163);
    }

    @Test
    @DisplayName("R164 Attack")
    void r164Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R164);
        checkShield(poisonedClones, XDSFaultEnum.R164);
    }

    @Test
    @DisplayName("R167 Attack")
    void r167Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R167);
        checkShield(poisonedClones, XDSFaultEnum.R167);
    }

    @Test
    @DisplayName("R168 Attack")
    void r168Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R168);
        checkShield(poisonedClones, XDSFaultEnum.R168);
    }

    @Test
    @DisplayName("R169 Attack")
    void r169Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R169);
        checkShield(poisonedClones, XDSFaultEnum.R169);
    }

    @Test
    @DisplayName("R170 Attack")
    void r170Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R170);
        checkShield(poisonedClones, XDSFaultEnum.R170);
    }

    @Test
    @DisplayName("R171 Attack")
    void r171Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R171);
        checkShield(poisonedClones, XDSFaultEnum.R171);
    }

    @Test
    @DisplayName("R173 Attack")
    void r173Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R173);
        checkShield(poisonedClones, XDSFaultEnum.R173);
    }

    @Test
    @DisplayName("R174 Attack")
    void r174Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R174);
        checkShield(poisonedClones, XDSFaultEnum.R174);
    }

    @Test
    @DisplayName("R175 Attack")
    void r175Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R175);
        checkShield(poisonedClones, XDSFaultEnum.R175);
    }

    @Test
    @DisplayName("R176 Attack")
    void r176Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R176);
        checkShield(poisonedClones, XDSFaultEnum.R176);
    }

    @Test
    @DisplayName("R177 Attack")
    void r177Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R177);
        checkShield(poisonedClones, XDSFaultEnum.R177);
    }

    @Test
    @DisplayName("R185 Attack")
    void r185Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R185);
        checkShield(poisonedClones, XDSFaultEnum.R185);
    }

    @Test
    @DisplayName("R186 Attack")
    void r186Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R186);
        checkShield(poisonedClones, XDSFaultEnum.R186);
    }

    @Test
    @DisplayName("R187 Attack")
    void r187Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R187);
        checkShield(poisonedClones, XDSFaultEnum.R187);
    }

    @Test
    @DisplayName("R189 Attack")
    void r189Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R189);
        checkShield(poisonedClones, XDSFaultEnum.R189);
    }

    @Test
    @DisplayName("R190 Attack")
    void r190Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R190);
        checkShield(poisonedClones, XDSFaultEnum.R190);
    }

    @Test
    @DisplayName("R191 Attack")
    void r191Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R191);
        checkShield(poisonedClones, XDSFaultEnum.R191);
    }

    @Test
    @DisplayName("R192 Attack")
    void r192Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R192);
        checkShield(poisonedClones, XDSFaultEnum.R192);
    }

    @Test
    @DisplayName("R193 Attack")
    void r193Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT4);
        checkShield(poisonedClones, XDSFaultEnum.PIT4);
    }

    @Test
    @DisplayName("R194 Attack")
    void r194Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R193);
        checkShield(poisonedClones, XDSFaultEnum.R193);
    }

    @Test
    @DisplayName("R195 Attack")
    void r195Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R195);
        checkShield(poisonedClones, XDSFaultEnum.R195);
    }

    @Test
    @DisplayName("R196 Attack")
    void r196Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R196);
        checkShield(poisonedClones, XDSFaultEnum.R196);
    }

    @Test
    @DisplayName("R197 Attack")
    void r197Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R197);
        checkShield(poisonedClones, XDSFaultEnum.R197);
    }

    @Test
    @DisplayName("R198 Attack")
    void r198Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R198);
        checkShield(poisonedClones, XDSFaultEnum.R198);
    }

    @Test
    @DisplayName("R199 Attack")
    void r199Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R199);
        checkShield(poisonedClones, XDSFaultEnum.R199);
    }

    @Test
    @DisplayName("R200 Attack")
    void r200Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R200);
        checkShield(poisonedClones, XDSFaultEnum.R200);
    }

    @Test
    @DisplayName("R201 Attack")
    void r201Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R201);
        checkShield(poisonedClones, XDSFaultEnum.R201);
    }

    @Test
    @DisplayName("R203 Attack")
    void r203Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R203);
        checkShield(poisonedClones, XDSFaultEnum.R203);
    }

    @Test
    @DisplayName("R204 Attack")
    void r204Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R204);
        checkShield(poisonedClones, XDSFaultEnum.R204);
    }

    @Test
    @DisplayName("R205 Attack")
    void r205Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R205);
        checkShield(poisonedClones, XDSFaultEnum.R205);
    }

    @Test
    @DisplayName("R206 Attack")
    void r206Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R206);
        checkShield(poisonedClones, XDSFaultEnum.R206);
    }

    @Test
    @DisplayName("R210 Attack")
    void r210Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R210);
        checkShield(poisonedClones, XDSFaultEnum.R210);
    }

    @Test
    @DisplayName("R211 Attack")
    void r211Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R211);
        checkShield(poisonedClones, XDSFaultEnum.R211);
    }

    @Test
    @DisplayName("R212 Attack")
    void r212Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R212);
        checkShield(poisonedClones, XDSFaultEnum.R212);
    }

    @Test
    @DisplayName("R213 Attack")
    void r213Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R213);
        checkShield(poisonedClones, XDSFaultEnum.R213);
    }

    @Test
    @DisplayName("R214 Attack")
    void r214Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R214);
        checkShield(poisonedClones, XDSFaultEnum.R214);
    }

    @Test
    @DisplayName("R217 Attack")
    void r217Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R217);
        checkShield(poisonedClones, XDSFaultEnum.R217);
    }

    @Test
    @DisplayName("R218 Attack")
    void r218Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R218);
        checkShield(poisonedClones, XDSFaultEnum.R218);
    }

    @Test
    @DisplayName("R219 Attack")
    void r219Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R219);
        checkShield(poisonedClones, XDSFaultEnum.R219);
    }

    @Test
    @DisplayName("R228 Attack")
    void r228Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R228);
        checkShield(poisonedClones, XDSFaultEnum.R228);
    }

    @Test
    @DisplayName("R229 Attack")
    void r229Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R229);
        checkShield(poisonedClones, XDSFaultEnum.R229);
    }

    @Test
    @DisplayName("R230 Attack")
    void r230Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R230);
        checkShield(poisonedClones, XDSFaultEnum.R230);
    }

    @Test
    @DisplayName("R231 Attack")
    void r231Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R231);
        checkShield(poisonedClones, XDSFaultEnum.R231);
    }



    // ===== Query (soap-query-request.xml) =====

    @Test
    @DisplayName("Q1 Attack")
    void q1Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q1);
        checkShield(poisonedClones, XDSFaultEnum.Q1);
    }

    @Test
    @DisplayName("Q2 Attack")
    void q2Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q2);
        checkShield(poisonedClones, XDSFaultEnum.Q2);
    }

    @Test
    @DisplayName("Q3 Attack")
    void q3Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q3);
        checkShield(poisonedClones, XDSFaultEnum.Q3);
    }

    @Test
    @DisplayName("Q4 Attack")
    void q4Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q4);
        checkShield(poisonedClones, XDSFaultEnum.Q4);
    }

    @Test
    @Disabled("Q5 non può presentarsi: il gateway usa solo GetDocuments, che non prevede $XDSDocumentEntryPatientId")
    @DisplayName("Q5 Attack")
    void q5Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q5);
        checkShield(poisonedClones, XDSFaultEnum.Q5);
    }

    @Test
    @Disabled("Q6 non può presentarsi: il gateway usa solo GetDocuments, che non prevede $XDSDocumentEntryStatus")
    @DisplayName("Q6 Attack")
    void q6Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q6);
        checkShield(poisonedClones, XDSFaultEnum.Q6);
    }

    @Test
    @Disabled("Q7 non può presentarsi: il gateway usa solo GetDocuments, che non prevede $XDSDocumentEntryCreationTimeFrom")
    @DisplayName("Q7 Attack")
    void q7Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q7);
        checkShield(poisonedClones, XDSFaultEnum.Q7);
    }

    @Test
    @Disabled("Q8 non può presentarsi: il gateway usa solo GetDocuments, che non prevede $XDSDocumentEntryCreationTimeTo")
    @DisplayName("Q8 Attack")
    void q8Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q8);
        checkShield(poisonedClones, XDSFaultEnum.Q8);
    }

    @Test
    @Disabled("Q9 non può presentarsi: il gateway usa solo GetDocuments, che non prevede le date di creazione")
    @DisplayName("Q9 Attack")
    void q9Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q9);
        checkShield(poisonedClones, XDSFaultEnum.Q9);
    }

    @Test
    @DisplayName("Q10 Attack")
    void q10Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q10);
        checkShield(poisonedClones, XDSFaultEnum.Q10);
    }

    @Test
    @Disabled("Q12 non può presentarsi: il gateway usa solo GetDocuments, che non prevede $XDSDocumentEntryTypeCode")
    @DisplayName("Q12 Attack")
    void q12Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q12);
        checkShield(poisonedClones, XDSFaultEnum.Q12);
    }

    @Test
    @DisplayName("Q13 Attack")
    void q13Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q13);
        checkShield(poisonedClones, XDSFaultEnum.Q13);
    }

    @Test
    @Disabled("Q15 non può presentarsi: il gateway non valorizza homeCommunityId")
    @DisplayName("Q15 Attack")
    void q15Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q15);
        checkShield(poisonedClones, XDSFaultEnum.Q15);
    }

    @Test
    @Disabled("Q18 non può presentarsi: le query del gateway non contengono il typeCode")
    @DisplayName("Q18 Attack")
    void q18Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q18);
        checkShield(poisonedClones, XDSFaultEnum.Q18);
    }

    @Test
    @Disabled("Q19 non può presentarsi: le query del gateway non contengono ObjectRef")
    @DisplayName("Q19 Attack")
    void q19Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q19);
        checkShield(poisonedClones, XDSFaultEnum.Q19);
    }

    @Test
    @DisplayName("QUS1 Attack")
    void qus1Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.QUS1);
        checkShield(poisonedClones, XDSFaultEnum.QUS1);
    }

    @Test
    @DisplayName("QMP1 Attack")
    void qmp1Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.QMP1);
        checkShield(poisonedClones, XDSFaultEnum.QMP1);
    }

    @Test
    @DisplayName("QMP2 Attack")
    void qmp2Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.QMP2);
        checkShield(poisonedClones, XDSFaultEnum.QMP2);
    }

    @Test
    @Disabled("QMP3 non può presentarsi: il gateway non usa la query FindDocuments")
    @DisplayName("QMP3 Attack")
    void qmp3Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.QMP3);
        checkShield(poisonedClones, XDSFaultEnum.QMP3);
    }

    @Test
    @Disabled("QMP4 non può presentarsi: il gateway non usa la query FindDocuments")
    @DisplayName("QMP4 Attack")
    void qmp4Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.QMP4);
        checkShield(poisonedClones, XDSFaultEnum.QMP4);
    }

    // ===== Cancellazione (soap-delete-request.xml) =====

    @Test
    @DisplayName("D1 Attack")
    void d1Attack() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.D1);
        checkShield(poisonedClones, XDSFaultEnum.D1);
    }

    @Test
    @DisplayName("D2 Attack")
    void d2Attack() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.D2);
        checkShield(poisonedClones, XDSFaultEnum.D2);
    }

    @Test
    @DisplayName("D4 Attack")
    void d4Attack() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.D4);
        checkShield(poisonedClones, XDSFaultEnum.D4);
    }

    @Test
    @DisplayName("D5 Attack")
    void d5Attack() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.D5);
        checkShield(poisonedClones, XDSFaultEnum.D5);
    }

    @Test
    @DisplayName("D6 Attack")
    void d6Attack() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.D6);
        checkShield(poisonedClones, XDSFaultEnum.D6);
    }

    @Test
    @DisplayName("Original delete document passes every delete rule")
    void originalDeleteDocumentPassesEveryDeleteRule() throws Exception {
        SOAPPart original = getOriginalDeleteDocument();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (!isDeleteRule(fault)) {
                continue;
            }
            AssertionResultDto result = applicationContext.getBean(fault.getAssertion()).evaluate(original);
            assertTrue(result.getOutput(), fault + ": la cancellazione originale non supera la regola");
        }
    }

    @Test
    @DisplayName("Original query document passes every query rule")
    void originalQueryDocumentPassesEveryQueryRule() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (!isQueryRule(fault)) {
                continue;
            }
            AssertionResultDto result = applicationContext.getBean(fault.getAssertion()).evaluate(original);
            assertTrue(result.getOutput(), fault + ": la query originale non supera la regola");
        }
    }

    @Test
    @DisplayName("Original document passes every rule")
    void originalDocumentPassesEveryRule() throws Exception {
        SOAPPart original = getOriginalDocument();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            AssertionResultDto result = applicationContext.getBean(fault.getAssertion()).evaluate(original);
            assertTrue(result.getOutput(), fault + ": il documento originale non supera la regola");
        }
    }

    @Test
    @DisplayName("Open Fire")
    void openfire() throws Exception {

    	Integer counter = 0;
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {

            List<SOAPPart> poisonedClones = sme.mutate(getOriginalDocument(fault), fault);

        	counter += checkShield(poisonedClones, fault);

        }
        
        log.info("FAULT FIRED: " + XDSFaultEnum.values().length + " FAULT REFLECTED: " + counter);
    }

	private Integer checkShield(List<SOAPPart> poisonedClones, XDSFaultEnum fault) {
        Integer counter = 0;

		for (SOAPPart poisonedClone : poisonedClones) {
			counter++;
            log.info("=============================");
            log.info("Checking response to attack: " + fault);
            savePoisonedMessage(poisonedClone, fault, counter);
            // Si valuta solo la regola del test: se si eseguisse l'intero shield, un'altra regola che controlla lo
            // stesso elemento e viene prima nell'enum potrebbe bloccare il messaggio al posto di questa.
            ShieldException shieldException = assertThrows(
                    ShieldException.class,
                    () -> shieldAssertionEngine.evaluate(poisonedClone, fault),
                    fault + ": il poison non viene rilevato dalla regola"
            );
            log.info(shieldException.getClass().getName() + " -> " + shieldException.getMessage());

            assertEquals(fault, shieldException.getFault());
            log.info("Shield block attack: " + shieldException.getFault());
            log.info("=============================");
        }
		return counter;
	}
    
    /**
     * Salva il messaggio avvelenato in target/shield-poison/&lt;CODICE&gt;-poison-&lt;n&gt;.xml, per verificare cosa ha
     * modificato il poison rispetto a src/test/resources/Files/soap-request.xml.
     */
    private void savePoisonedMessage(SOAPPart poisoned, XDSFaultEnum fault, int index) {
        try {
            java.nio.file.Files.createDirectories(POISON_DUMP_DIR);
            java.nio.file.Path file = POISON_DUMP_DIR.resolve(fault + "-poison-" + index + ".xml");
            javax.xml.transform.Transformer transformer = javax.xml.transform.TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(javax.xml.transform.OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.transform(new javax.xml.transform.dom.DOMSource(poisoned),
                    new javax.xml.transform.stream.StreamResult(file.toFile()));
            log.info("Poisoned message saved: " + file.toAbsolutePath());
        } catch (Exception e) {
            log.warn("Unable to save poisoned message for " + fault, e);
        }
    }

    private SOAPPart getOriginalDocument() {
        return loadDocument("/Files/soap-request.xml");
    }

    /** Query GetDocuments di esempio, su cui agiscono le regole di query (Q*, QUS*, QMP*). */
    private SOAPPart getOriginalQueryDocument() {
        return loadDocument("/Files/soap-query-request.xml");
    }

    /** Cancellazione di esempio (RemoveObjectsRequest), su cui agiscono le regole di cancellazione (D*). */
    private SOAPPart getOriginalDeleteDocument() {
        return loadDocument("/Files/soap-delete-request.xml");
    }

    /** Documento di partenza per la regola: query, cancellazione o registrazione. */
    private SOAPPart getOriginalDocument(XDSFaultEnum fault) {
        if (isQueryRule(fault)) {
            return getOriginalQueryDocument();
        }
        return isDeleteRule(fault) ? getOriginalDeleteDocument() : getOriginalDocument();
    }

    private static boolean isDeleteRule(XDSFaultEnum fault) {
        return it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.AbstractShieldDeleteAssertion.class
                .isAssignableFrom(fault.getAssertion());
    }

    private static boolean isQueryRule(XDSFaultEnum fault) {
        return it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.AbstractShieldQueryAssertion.class
                .isAssignableFrom(fault.getAssertion());
    }

    private SOAPPart loadDocument(String resource) {

        try (InputStream is =
                     getClass().getResourceAsStream(resource)) {

            MessageFactory factory =
                    MessageFactory.newInstance(SOAPConstants.SOAP_1_2_PROTOCOL);

            SOAPMessage soapMessage =
                    factory.createMessage(null, is);

            return soapMessage.getSOAPPart();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
}
