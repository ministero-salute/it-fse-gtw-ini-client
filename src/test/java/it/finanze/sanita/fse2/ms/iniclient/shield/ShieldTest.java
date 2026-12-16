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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum;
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

	    @Autowired
	    private it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility xPathUtility;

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
    @DisplayName("PIT29 Attack")
    void pit29Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT29);
        checkShield(poisonedClones, XDSFaultEnum.PIT29);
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
    @DisplayName("PIT52 Attack")
    void pit52Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT52);
        checkShield(poisonedClones, XDSFaultEnum.PIT52);
    }

    @Test
    @DisplayName("PIT61 Attack")
    void pit61Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PIT61);
        checkShield(poisonedClones, XDSFaultEnum.PIT61);
    }

    @Test
    @DisplayName("PIT61 passa con accesso in emergenza e Profilo Sanitario Sintetico")
    void pit61PassesForEmergencyWithPatientSummary() throws Exception {
        SOAPPart document = getOriginalDocument();
        xPathUtility.injectText(document,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SAML_PURPOSE_OF_USE_VALUES, "EMERGENCY");
        xPathUtility.injectText(document,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES,
                "('60591-5^^2.16.840.1.113883.6.1')");
        assertTrue(applicationContext.getBean(XDSFaultEnum.PIT61.getAssertion()).evaluate(document).getOutput());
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
    @DisplayName("PFC1 Attack")
    void pfc1Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.PFC1);
        checkShield(poisonedClones, XDSFaultEnum.PFC1);
    }

    /**
     * PFC1 verifica la firma con la chiave pubblica del certificato nel KeyInfo: le richieste di esempio, firmate con il
     * certificato del gateway, devono superarla, sia la registrazione sia la query e la cancellazione.
     */
    @Test
    @DisplayName("PFC1 accepts the signature of the original documents")
    void pfc1AcceptsOriginalSignatures() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.PFC1.getAssertion());
        assertTrue(assertion.evaluate(getOriginalDocument()).getOutput(), "PFC1: soap-request.xml");
        assertTrue(assertion.evaluate(getOriginalQueryDocument()).getOutput(), "PFC1: soap-query-request.xml");
        assertTrue(assertion.evaluate(getOriginalDeleteDocument()).getOutput(), "PFC1: soap-delete-request.xml");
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
    @DisplayName("R6 Attack")
    void r6Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R6);
        checkShield(poisonedClones, XDSFaultEnum.R6);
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
    @DisplayName("R21 Attack")
    void r21Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R21);
        checkShield(poisonedClones, XDSFaultEnum.R21);
    }

    /**
     * L'homeCommunityId (attributo {@code home}) è facoltativo: le regole "Mismatch between homeCommunityId…" lo
     * controllano solo quando è presente. Passano se manca ovunque, se lo dichiarano solo ExtrinsicObject e
     * RegistryPackage, e se tutti gli elementi dichiarano lo stesso valore; in quest'ultimo caso passa anche lo shield
     * completo.
     */
    @Test
    @DisplayName("homeCommunityId rules pass when home is absent or consistent")
    void homeCommunityIdRulesPassWhenAbsentOrConsistent() throws Exception {
        List<XDSFaultEnum> rules = List.of(XDSFaultEnum.R21, XDSFaultEnum.R27, XDSFaultEnum.R33, XDSFaultEnum.R37,
                XDSFaultEnum.R42, XDSFaultEnum.R47, XDSFaultEnum.R52, XDSFaultEnum.R57, XDSFaultEnum.R70, XDSFaultEnum.R77,
                XDSFaultEnum.R88, XDSFaultEnum.R93, XDSFaultEnum.R100, XDSFaultEnum.R106, XDSFaultEnum.R112);
        List<it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum> owners = List.of(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE);
        List<it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum> children = List.of(
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_CLASS_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_FORMAT_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_FACILITY_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_PRACTICE_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_PATIENT_ID,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_CONTENT_TYPE_CODE_CLASSIFICATION,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID);
        String home = "urn:oid:2.16.840.1.113883.2.9.2.120";

        SOAPPart withoutHome = getOriginalDocument();
        SOAPPart ownersOnly = getOriginalDocument();
        setHome(ownersOnly, owners, home);
        SOAPPart consistent = getOriginalDocument();
        setHome(consistent, owners, home);
        setHome(consistent, children, home);

        for (XDSFaultEnum fault : rules) {
            var assertion = applicationContext.getBean(fault.getAssertion());
            assertTrue(assertion.evaluate(withoutHome).getOutput(), fault + ": homeCommunityId assente");
            assertTrue(assertion.evaluate(ownersOnly).getOutput(), fault + ": homeCommunityId solo su ExtrinsicObject e RegistryPackage");
            assertTrue(assertion.evaluate(consistent).getOutput(), fault + ": homeCommunityId uguale ovunque");
        }
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(consistent), "homeCommunityId uguale ovunque");
    }

    /** Imposta l'attributo {@code home} su tutti gli elementi selezionati dalle XPath. */
    private void setHome(SOAPPart document, List<it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum> xpaths, String home) throws Exception {
        for (it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum xpath : xpaths) {
            org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, xpath);
            assertTrue(nodes.getLength() > 0, xpath + " non trovato");
            for (int i = 0; i < nodes.getLength(); i++) {
                ((org.w3c.dom.Element) nodes.item(i)).setAttribute("home", home);
            }
        }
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

    /**
     * R25 e R91 verificano solo il valore dei campi dell'autore: se la Classification o uno slot mancano, o se un valore
     * è vuoto, la regola passa. La presenza è compito di R17 / R219, il valore vuoto di R174, R175 e R177.
     */
    @Test
    @DisplayName("R25 e R91 passano se manca uno slot dell'autore o un valore è vuoto")
    void r25AndR91PassWhenAuthorSlotMissingOrEmpty() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> documents = new java.util.ArrayList<>();
        for (XDSFaultEnum fault : List.of(XDSFaultEnum.R17, XDSFaultEnum.R219, XDSFaultEnum.R175, XDSFaultEnum.R177)) {
            documents.addAll(sme.mutate(original, fault));
        }
        List<Class<? extends it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.AbstractShieldPoison>> institutionEmpty = List.of(
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174EmptyPoison.class,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174MissingPoison.class,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174SubmissionSetNoValuePoison.class,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173SubmissionSetEmptyPoison.class);
        for (Class<? extends it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.AbstractShieldPoison> poison : institutionEmpty) {
            documents.add(applicationContext.getBean(poison).mutate(original));
        }
        for (SOAPPart document : documents) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R25.getAssertion()).evaluate(document).getOutput(), "R25");
            assertTrue(applicationContext.getBean(XDSFaultEnum.R91.getAssertion()).evaluate(document).getOutput(), "R91");
        }
    }

    @Test
    @DisplayName("R26 Attack")
    void r26Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R26);
        checkShield(poisonedClones, XDSFaultEnum.R26);
    }

    @Test
    @DisplayName("R27 Attack")
    void r27Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R27);
        checkShield(poisonedClones, XDSFaultEnum.R27);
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
    @DisplayName("R33 Attack")
    void r33Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R33);
        checkShield(poisonedClones, XDSFaultEnum.R33);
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

    /**
     * L'eventCodeList è facoltativa: se il metadato è assente le regole che la riguardano devono passare.
     */
    @Test
    @DisplayName("eventCodeList rules pass when eventCodeList is absent")
    void eventCodeListRulesPassWhenAbsent() throws Exception {
        SOAPPart withoutEventCodeList = getOriginalDocument();
        org.w3c.dom.NodeList events = xPathUtility.extractNodes(withoutEventCodeList,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = events.getLength() - 1; i >= 0; i--) {
            events.item(i).getParentNode().removeChild(events.item(i));
        }
        assertEquals(0, xPathUtility.extractNodes(withoutEventCodeList,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).getLength());
        for (XDSFaultEnum fault : List.of(XDSFaultEnum.R36, XDSFaultEnum.R37, XDSFaultEnum.R38, XDSFaultEnum.R39,
                XDSFaultEnum.R40, XDSFaultEnum.R189, XDSFaultEnum.R210)) {
            assertTrue(applicationContext.getBean(fault.getAssertion()).evaluate(withoutEventCodeList).getOutput(),
                    fault + ": con l'eventCodeList assente la regola deve passare");
        }
    }

    /**
     * Con l'eventCodeList presente, ogni regola controlla solo il proprio aspetto: R40 il valore del codice, R210 il
     * codice vuoto. Più atti clinici corretti superano tutte le regole sull'eventCodeList e lo shield completo.
     */
    @Test
    @DisplayName("eventCodeList rules check only their own aspect when eventCodeList is present")
    void eventCodeListRulesCheckOnlyTheirOwnAspect() throws Exception {
        for (SOAPPart emptyCode : sme.mutate(getOriginalDocument(), XDSFaultEnum.R210)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R40.getAssertion()).evaluate(emptyCode).getOutput(),
                    "R40: il codice vuoto è compito di R210");
        }
        SOAPPart twoEvents = getOriginalDocument();
        org.w3c.dom.Element first = (org.w3c.dom.Element) xPathUtility.extractNodes(twoEvents,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).item(0);
        org.w3c.dom.Element second = (org.w3c.dom.Element) first.cloneNode(true);
        second.setAttribute("id", "IdEventCodeList_2");
        first.getParentNode().insertBefore(second, first.getNextSibling());
        assertEquals(3, xPathUtility.extractNodes(twoEvents, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).getLength());
        for (XDSFaultEnum fault : List.of(XDSFaultEnum.R36, XDSFaultEnum.R37, XDSFaultEnum.R38, XDSFaultEnum.R39,
                XDSFaultEnum.R40, XDSFaultEnum.R189, XDSFaultEnum.R210)) {
            assertTrue(applicationContext.getBean(fault.getAssertion()).evaluate(twoEvents).getOutput(),
                    fault + ": con due atti clinici corretti la regola deve passare");
        }
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(twoEvents), "due atti clinici corretti");
    }

    @Test
    @DisplayName("R230 passa se lo slot SubjectApplication è assente (opzionale nel transitorio)")
    void r230PassesWhenSubjectApplicationAbsent() throws Exception {
        SOAPPart withoutSlot = getOriginalDocument();
        xPathUtility.remove(withoutSlot,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION);
        assertEquals(0, xPathUtility.extractNodes(withoutSlot,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION).getLength());
        assertTrue(applicationContext.getBean(XDSFaultEnum.R230.getAssertion()).evaluate(withoutSlot).getOutput());
    }

    @Test
    @DisplayName("R37 Attack")
    void r37Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R37);
        checkShield(poisonedClones, XDSFaultEnum.R37);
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
    @DisplayName("R42 Attack")
    void r42Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R42);
        checkShield(poisonedClones, XDSFaultEnum.R42);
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

    /**
     * R45 verifica solo che il formatCode valorizzato sia tra i codici ammessi: con il codice vuoto o assente la regola
     * passa, perché è compito di R65 e R192. Ogni codice ammesso deve passare.
     */
    @Test
    @DisplayName("R45 passa se il formatCode è vuoto o assente e accetta tutti i codici ammessi")
    void r45PassesWhenFormatCodeEmptyOrAllowed() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> documents = new java.util.ArrayList<>(sme.mutate(original, XDSFaultEnum.R65));
        documents.addAll(sme.mutate(original, XDSFaultEnum.R192));
        for (SOAPPart document : documents) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R45.getAssertion()).evaluate(document).getOutput(),
                    "R45: con il formatCode vuoto o assente la regola deve passare");
        }
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        for (String code : it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldValueSets.FORMAT_CODE_CODES) {
            SOAPPart document = getOriginalDocument();
            shieldXPath.setAttribute(document,
                    it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_FORMAT_CODE_CLASSIFICATION,
                    "nodeRepresentation", code);
            assertTrue(applicationContext.getBean(XDSFaultEnum.R45.getAssertion()).evaluate(document).getOutput(),
                    "R45: il codice ammesso " + code + " deve passare");
        }
    }

    @Test
    @DisplayName("R46 Attack")
    void r46Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R46);
        checkShield(poisonedClones, XDSFaultEnum.R46);
    }

    @Test
    @DisplayName("R47 Attack")
    void r47Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R47);
        checkShield(poisonedClones, XDSFaultEnum.R47);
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
    @DisplayName("R52 Attack")
    void r52Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R52);
        checkShield(poisonedClones, XDSFaultEnum.R52);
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
    @DisplayName("R56 accetta il display name del typeCode in inglese e in italiano")
    void r56AcceptsEnglishAndItalianDisplayName() throws Exception {
        // soap-request.xml ha typeCode 82593-5: inglese LOINC, italiano del gateway, maiuscole diverse.
        for (String displayName : List.of("Immunization summary report", "Certificato vaccinale", "CERTIFICATO VACCINALE")) {
            SOAPPart document = getOriginalDocument();
            xPathUtility.injectText(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.R56_TYPECODE_DISPLAY_NAME, displayName);
            assertTrue(applicationContext.getBean(XDSFaultEnum.R56.getAssertion()).evaluate(document).getOutput(),
                    "R56 deve accettare il display name '" + displayName + "'");
        }
        // Un display name che appartiene a un altro codice resta un errore.
        SOAPPart document = getOriginalDocument();
        xPathUtility.injectText(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.R56_TYPECODE_DISPLAY_NAME, "Nota di consulto");
        assertFalse(applicationContext.getBean(XDSFaultEnum.R56.getAssertion()).evaluate(document).getOutput());
    }

    @Test
    @DisplayName("R57 Attack")
    void r57Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R57);
        checkShield(poisonedClones, XDSFaultEnum.R57);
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
    @DisplayName("R61 Attack")
    void r61Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R61);
        checkShield(poisonedClones, XDSFaultEnum.R61);
    }

    @Test
    @DisplayName("R62 Attack")
    void r62Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R62);
        checkShield(poisonedClones, XDSFaultEnum.R62);
    }

    /**
     * R61 verifica il classificationScheme solo sulle Classification esterne: quelle interne, che si identificano con
     * il classificationNode (SubmissionSet, limitedMetadata), non hanno lo scheme e devono passare. R62 controlla il
     * limitedMetadata solo se è presente, e lo accetta se il classifiedObject è l'id del ExtrinsicObject.
     */
    @Test
    @DisplayName("R61 ignores internal classifications and R62 accepts a correct limitedMetadata")
    void r61IgnoresInternalClassificationsAndR62AcceptsCorrectLimitedMetadata() throws Exception {
        SOAPPart original = getOriginalDocument();
        assertEquals(0, xPathUtility.extractNodes(original, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_LIMITED_METADATA_CLASSIFICATION).getLength());
        assertTrue(applicationContext.getBean(XDSFaultEnum.R62.getAssertion()).evaluate(original).getOutput(),
                "R62: con il limitedMetadata assente la regola deve passare");

        SOAPPart withLimitedMetadata = getOriginalDocument();
        org.w3c.dom.Element extrinsicObject = (org.w3c.dom.Element) xPathUtility.extractNodes(withLimitedMetadata,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        org.w3c.dom.Element limitedMetadata = withLimitedMetadata.createElementNS(extrinsicObject.getNamespaceURI(), "Classification");
        limitedMetadata.setAttribute("id", "IdLimitedMetadata");
        limitedMetadata.setAttribute("classificationNode", "urn:uuid:ab9b591b-83ab-4d03-8f5d-f93b1fb92e85");
        limitedMetadata.setAttribute("classifiedObject", extrinsicObject.getAttribute("id"));
        limitedMetadata.setAttribute("objectType", "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification");
        extrinsicObject.insertBefore(limitedMetadata,
                xPathUtility.extractNodes(withLimitedMetadata, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION).item(0));
        assertEquals(1, xPathUtility.extractNodes(withLimitedMetadata, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_LIMITED_METADATA_CLASSIFICATION).getLength());
        for (XDSFaultEnum fault : List.of(XDSFaultEnum.R61, XDSFaultEnum.R62)) {
            assertTrue(applicationContext.getBean(fault.getAssertion()).evaluate(withLimitedMetadata).getOutput(),
                    fault + ": con il limitedMetadata corretto la regola deve passare");
        }
        assertEquals(1, xPathUtility.extractNodes(original, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION).getLength());
        assertTrue(applicationContext.getBean(XDSFaultEnum.R61.getAssertion()).evaluate(original).getOutput(),
                "R61: la Classification del SubmissionSet non ha lo scheme e deve passare");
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
    @DisplayName("R70 Attack")
    void r70Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R70);
        checkShield(poisonedClones, XDSFaultEnum.R70);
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
    @DisplayName("R77 Attack")
    void r77Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R77);
        checkShield(poisonedClones, XDSFaultEnum.R77);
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

    /**
     * R80 accetta le forme di CONF-18 dell'affinity domain, con o senza il prefisso {@code urn:oid:}: FSE regionale,
     * MDS, SASN e Gateway 950 ({@code 2.16.840.1.113883.2.9.2.[CODICE].4.4^X}, codice senza zeri iniziali) e Sistema TS
     * ({@code 2.16.840.1.113883.2.9.4.3.8^Y}). Il valore vuoto è compito di R200.
     */
    @Test
    @DisplayName("R80 accepts every uniqueId form of the affinity domain")
    void r80AcceptsAffinityDomainForms() throws Exception {
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        var assertion = applicationContext.getBean(XDSFaultEnum.R80.getAssertion());
        for (String value : List.of(
                "2.16.840.1.113883.2.9.2.80.4.4^514782",
                "urn:oid:2.16.840.1.113883.2.9.2.120.4.4^DOC-20261023-000001",
                "2.16.840.1.113883.2.9.2.10.4.4^1",
                "2.16.840.1.113883.2.9.2.41.4.4^1",
                "2.16.840.1.113883.2.9.2.200.4.4^200408.PROVAX00X00X000Y.20261208052619534.CBhBTg",
                "2.16.840.1.113883.2.9.2.999.4.4^1",
                "2.16.840.1.113883.2.9.2.1.4.4^1",
                "2.16.840.1.113883.2.9.2.950.4.4^1",
                "urn:oid:2.16.840.1.113883.2.9.2.950.4.4^DOC-GTW-000001",
                "2.16.840.1.113883.2.9.4.3.8^1200A4000000001",
                "urn:oid:2.16.840.1.113883.2.9.4.3.8^1200A4000000001",
                "")) {
            SOAPPart document = getOriginalDocument();
            shieldXPath.setAttribute(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID, "value", value);
            assertTrue(assertion.evaluate(document).getOutput(), "R80: '" + value + "' deve passare");
        }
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
    @DisplayName("R88 Attack")
    void r88Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R88);
        checkShield(poisonedClones, XDSFaultEnum.R88);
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
    @DisplayName("R93 Attack")
    void r93Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R93);
        checkShield(poisonedClones, XDSFaultEnum.R93);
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
    @DisplayName("R97 Attack")
    void r97Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R97);
        checkShield(poisonedClones, XDSFaultEnum.R97);
    }

    /**
     * R97 controlla il limitedMetadata del SubmissionSet solo se è presente: passa se manca e se il classifiedObject è
     * l'id del RegistryPackage. Un limitedMetadata corretto supera anche lo shield completo (es. R61, che salta le
     * Classification interne).
     */
    @Test
    @DisplayName("R97 passes when SubmissionSet.limitedMetadata is absent or correct")
    void r97PassesWhenLimitedMetadataAbsentOrCorrect() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R97.getAssertion());
        SOAPPart original = getOriginalDocument();
        assertEquals(0, xPathUtility.extractNodes(original, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_LIMITED_METADATA_CLASSIFICATION).getLength());
        assertTrue(assertion.evaluate(original).getOutput(), "R97: con il limitedMetadata assente la regola deve passare");

        SOAPPart withLimitedMetadata = getOriginalDocument();
        org.w3c.dom.Element registryPackage = (org.w3c.dom.Element) xPathUtility.extractNodes(withLimitedMetadata,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE).item(0);
        org.w3c.dom.Element limitedMetadata = withLimitedMetadata.createElementNS(registryPackage.getNamespaceURI(), "Classification");
        limitedMetadata.setAttribute("id", "IdSubmissionSetLimitedMetadata");
        limitedMetadata.setAttribute("classificationNode", "urn:uuid:5003a9db-8d8d-49e6-bf0c-990e34ac7707");
        limitedMetadata.setAttribute("classifiedObject", registryPackage.getAttribute("id"));
        limitedMetadata.setAttribute("objectType", "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification");
        registryPackage.insertBefore(limitedMetadata,
                xPathUtility.extractNodes(withLimitedMetadata, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION).item(0));
        assertEquals(1, xPathUtility.extractNodes(withLimitedMetadata, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_LIMITED_METADATA_CLASSIFICATION).getLength());
        assertTrue(assertion.evaluate(withLimitedMetadata).getOutput(), "R97: con il limitedMetadata corretto la regola deve passare");
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(withLimitedMetadata), "limitedMetadata del SubmissionSet corretto");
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
    @DisplayName("R100 Attack")
    void r100Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R100);
        checkShield(poisonedClones, XDSFaultEnum.R100);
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
    @DisplayName("R106 Attack")
    void r106Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R106);
        checkShield(poisonedClones, XDSFaultEnum.R106);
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

    /**
     * R109 accetta il sourceId di ogni regione o provincia autonoma, di MDS e di SASN, con il codice senza zeri iniziali
     * (es. Emilia-Romagna 080 → {@code 2.16.840.1.113883.2.9.2.80}). Il valore vuoto è compito di R206.
     */
    @Test
    @DisplayName("R109 accepts the sourceId of every region, MDS and SASN")
    void r109AcceptsEveryOrganization() throws Exception {
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        var assertion = applicationContext.getBean(XDSFaultEnum.R109.getAssertion());
        List<String> values = new java.util.ArrayList<>();
        for (String code : List.of("10", "20", "30", "41", "42", "50", "60", "70", "80", "90", "100", "110", "120", "130",
                "140", "150", "160", "170", "180", "190", "200", "999", "1")) {
            values.add("2.16.840.1.113883.2.9.2." + code);
        }
        values.add("");
        for (String value : values) {
            SOAPPart document = getOriginalDocument();
            shieldXPath.setAttribute(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID, "value", value);
            assertTrue(assertion.evaluate(document).getOutput(), "R109: '" + value + "' deve passare");
        }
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
    @DisplayName("R112 Attack")
    void r112Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R112);
        checkShield(poisonedClones, XDSFaultEnum.R112);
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
    @DisplayName("R146 Attack")
    void r146Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R146);
        checkShield(poisonedClones, XDSFaultEnum.R146);
    }

    /**
     * R153 controlla solo la presenza dell'Association HasMember, R146 solo il suo sourceObject: con l'Association assente
     * R146 passa, con il sourceObject sbagliato R153 passa. Il parametro $SUBMISSIONSET_ID$ riporta l'id del
     * RegistryPackage.
     */
    @Test
    @DisplayName("R146 and R153 split presence and sourceObject of the HasMember association")
    void r146AndR153SplitPresenceAndSource() throws Exception {
        for (SOAPPart missing : sme.mutate(getOriginalDocument(), XDSFaultEnum.R153)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R146.getAssertion()).evaluate(missing).getOutput(),
                    "R146: con l'Association assente la regola deve passare");
        }
        for (SOAPPart wrongSource : sme.mutate(getOriginalDocument(), XDSFaultEnum.R146)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R153.getAssertion()).evaluate(wrongSource).getOutput(),
                    "R153: con l'Association presente la regola deve passare");
            AssertionResultDto result = applicationContext.getBean(XDSFaultEnum.R146.getAssertion()).evaluate(wrongSource);
            assertFalse(result.getOutput());
            assertEquals("SubmissionSet1", result.getMessageParameters().get("$SUBMISSIONSET_ID$"));
        }
    }

    @Test
    @DisplayName("R148 Attack")
    void r148Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R148);
        checkShield(poisonedClones, XDSFaultEnum.R148);
    }

    @Test
    @DisplayName("R149 Attack")
    void r149Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R149);
        checkShield(poisonedClones, XDSFaultEnum.R149);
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
    @DisplayName("R156 Attack")
    void r156Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R156);
        checkShield(poisonedClones, XDSFaultEnum.R156);
    }

    /**
     * Il titolo è facoltativo: R156 passa se il Name dell'ExtrinsicObject è assente (come quando il CDA non ha il
     * titolo). Non guarda il Name delle Classification né quello del RegistryPackage.
     */
    @Test
    @DisplayName("R156 passes when the title is absent")
    void r156PassesWhenTitleAbsent() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R156.getAssertion());
        assertTrue(assertion.evaluate(getOriginalDocument()).getOutput(), "R156: titolo valorizzato");
        SOAPPart withoutTitle = getOriginalDocument();
        org.w3c.dom.Element extrinsicObject = (org.w3c.dom.Element) xPathUtility.extractNodes(withoutTitle,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        for (org.w3c.dom.Node node = extrinsicObject.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node instanceof org.w3c.dom.Element element && "Name".equals(element.getLocalName())) {
                extrinsicObject.removeChild(element);
                break;
            }
        }
        assertTrue(assertion.evaluate(withoutTitle).getOutput(), "R156: con il titolo assente la regola deve passare");
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(withoutTitle), "titolo assente");

        // Il titolo è solo quello del DocumentEntry: un Name del RegistryPackage non riguarda R156.
        SOAPPart submissionSetName = getOriginalDocument();
        org.w3c.dom.Element registryPackage = (org.w3c.dom.Element) xPathUtility.extractNodes(submissionSetName,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE).item(0);
        org.w3c.dom.Element name = submissionSetName.createElementNS(registryPackage.getNamespaceURI(), "Name");
        org.w3c.dom.Element localizedString = submissionSetName.createElementNS(registryPackage.getNamespaceURI(), "LocalizedString");
        localizedString.setAttribute("value", "");
        name.appendChild(localizedString);
        registryPackage.insertBefore(name, registryPackage.getFirstChild());
        assertTrue(assertion.evaluate(submissionSetName).getOutput(), "R156: il Name del RegistryPackage non è il titolo");
    }

    @Test
    @DisplayName("R158 Attack")
    void r158Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R158);
        checkShield(poisonedClones, XDSFaultEnum.R158);
    }

    @Test
    @DisplayName("R159 Attack")
    void r159Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R159);
        checkShield(poisonedClones, XDSFaultEnum.R159);
    }

    /**
     * R159 accetta gli identificativi simbolici di CONF-10 (es. Document00, Document01, Document1) e lascia l'entryUUID
     * vuoto a R11.
     */
    @Test
    @DisplayName("R159 accepts symbolic entryUUIDs")
    void r159AcceptsSymbolicEntryUuids() throws Exception {
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        var assertion = applicationContext.getBean(XDSFaultEnum.R159.getAssertion());
        for (String value : List.of("Document00", "Document01", "Document1", "DocEntry_1", "")) {
            SOAPPart document = getOriginalDocument();
            shieldXPath.setAttribute(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT, "id", value);
            assertTrue(assertion.evaluate(document).getOutput(), "R159: '" + value + "' deve passare");
        }
    }

    @Test
    @DisplayName("R160 Attack")
    void r160Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R160);
        checkShield(poisonedClones, XDSFaultEnum.R160);
    }

    @Test
    @DisplayName("R161 Attack")
    void r161Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R161);
        checkShield(poisonedClones, XDSFaultEnum.R161);
    }

    /**
     * R161 controlla solo che lo slot urn:ita:2022:description sia presente e valorizzato, non il contenuto; il caso è
     * suo e non di R14, che esclude lo slot.
     */
    @Test
    @DisplayName("R161 does not check the description content and R14 leaves the slot to R161")
    void r161DoesNotCheckContent() throws Exception {
        SOAPPart anyValue = getOriginalDocument();
        xPathUtility.injectText(anyValue,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_DESCRIPTION_VALUES,
                "descrizione libera senza formato");
        assertTrue(applicationContext.getBean(XDSFaultEnum.R161.getAssertion()).evaluate(anyValue).getOutput(),
                "R161: il contenuto del valore non viene verificato");
        for (SOAPPart empty : sme.mutate(getOriginalDocument(), XDSFaultEnum.R161)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R14.getAssertion()).evaluate(empty).getOutput(),
                    "R14: lo slot urn:ita:2022:description è compito di R161");
        }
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
    @DisplayName("R166 Attack")
    void r166Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R166);
        checkShield(poisonedClones, XDSFaultEnum.R166);
    }

    /**
     * R166 accetta le tre forme della referenceIdList dell'affinity domain (par. 2.14), passa se lo slot è assente e
     * non si applica all'aggiornamento (HasMember con PreviousVersion).
     */
    @Test
    @DisplayName("R166 accepts the affinity domain forms, the absent slot and updates")
    void r166AcceptsAffinityDomainForms() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R166.getAssertion());
        assertTrue(assertion.evaluate(getOriginalDocument()).getOutput(), "R166: slot assente");
        for (String value : List.of(
                "1200A4000000001^^^&2.16.840.1.113883.2.9.4.3.8&ISO^urn:ihe:iti:xds:2013:order",
                "100A00000439147^^^&2.16.840.1.113883.2.9.4.3.8&ISO^urn:ihe:iti:xds:2013:order",
                "PT0001^^^&2.16.840.1.113883.2.9.4.3.14&ISO^urn:ihe:iti:xds:2013:order",
                "PT0001^^^&2.16.840.1.113883.2.9.4.3.14.120.123456&ISO^urn:ihe:iti:xds:2013:order",
                "1203202500039485^^^&2.16.840.1.113883.2.9.2.120.120201&ISO^urn:ihe:iti:xds:2013:accession",
                "SLA20011203202500039485^^^&2.16.840.1.113883.2.9.2.70.70001&ISO^urn:ihe:iti:xds:2013:accession")) {
            SOAPPart document = getOriginalDocument();
            addReferenceIdList(document, value);
            assertTrue(assertion.evaluate(document).getOutput(), "R166: '" + value + "' deve passare");
        }
        for (SOAPPart wrong : sme.mutate(getOriginalDocument(), XDSFaultEnum.R166)) {
            org.w3c.dom.Element association = (org.w3c.dom.Element) xPathUtility.extractNodes(wrong,
                    it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION).item(0);
            String ns = association.getNamespaceURI();
            org.w3c.dom.Element slot = wrong.createElementNS(ns, "Slot");
            slot.setAttribute("name", "PreviousVersion");
            org.w3c.dom.Element valueList = wrong.createElementNS(ns, "ValueList");
            org.w3c.dom.Element value = wrong.createElementNS(ns, "Value");
            value.setTextContent("1");
            valueList.appendChild(value);
            slot.appendChild(valueList);
            association.appendChild(slot);
            assertTrue(assertion.evaluate(wrong).getOutput(), "R166: nell'aggiornamento la regola non si applica");
        }
    }

    private void addReferenceIdList(SOAPPart document, String referenceId) throws Exception {
        org.w3c.dom.Element extrinsicObject = (org.w3c.dom.Element) xPathUtility.extractNodes(document,
                it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        String ns = extrinsicObject.getNamespaceURI();
        org.w3c.dom.Element slot = document.createElementNS(ns, "Slot");
        slot.setAttribute("name", "urn:ihe:iti:xds:2013:referenceIdList");
        org.w3c.dom.Element valueList = document.createElementNS(ns, "ValueList");
        org.w3c.dom.Element value = document.createElementNS(ns, "Value");
        value.setTextContent(referenceId);
        valueList.appendChild(value);
        slot.appendChild(valueList);
        extrinsicObject.insertBefore(slot, extrinsicObject.getFirstChild());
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
    @DisplayName("R179 Attack")
    void r179Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R179);
        checkShield(poisonedClones, XDSFaultEnum.R179);
    }

    @Test
    @DisplayName("R180 Attack")
    void r180Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R180);
        checkShield(poisonedClones, XDSFaultEnum.R180);
    }

    @Test
    @DisplayName("R182 Attack")
    void r182Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R182);
        checkShield(poisonedClones, XDSFaultEnum.R182);
    }

    /**
     * authorSpecialty e authorTelecommunication sono facoltativi: R180 e R182 passano se lo slot è assente e, se è
     * presente, non ne verificano il formato.
     */
    @Test
    @DisplayName("R180 and R182 pass when the slot is absent and do not check the format")
    void r180AndR182PassWhenAbsentAndIgnoreFormat() throws Exception {
        for (XDSFaultEnum fault : List.of(XDSFaultEnum.R180, XDSFaultEnum.R182)) {
            assertTrue(applicationContext.getBean(fault.getAssertion()).evaluate(getOriginalDocument()).getOutput(),
                    fault + ": con lo slot assente la regola deve passare");
        }
        for (String slotName : List.of("authorSpecialty", "authorTelecommunication")) {
            SOAPPart document = getOriginalDocument();
            org.w3c.dom.Element author = (org.w3c.dom.Element) xPathUtility.extractNodes(document,
                    it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION).item(0);
            String ns = author.getNamespaceURI();
            org.w3c.dom.Element slot = document.createElementNS(ns, "Slot");
            slot.setAttribute("name", slotName);
            org.w3c.dom.Element valueList = document.createElementNS(ns, "ValueList");
            org.w3c.dom.Element value = document.createElementNS(ns, "Value");
            value.setTextContent("valore libero senza formato");
            valueList.appendChild(value);
            slot.appendChild(valueList);
            author.appendChild(slot);
            for (XDSFaultEnum fault : List.of(XDSFaultEnum.R180, XDSFaultEnum.R182)) {
                assertTrue(applicationContext.getBean(fault.getAssertion()).evaluate(document).getOutput(),
                        fault + ": " + slotName + " valorizzato deve passare");
            }
            assertDoesNotThrow(() -> shieldAssertionEngine.validate(document), slotName + " valorizzato");
        }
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

    /**
     * Presenza, valore vuoto e formato degli uniqueId sono regole diverse: R200 controlla solo il valore vuoto (di
     * DocumentEntry e SubmissionSet) e passa se l'ExternalIdentifier manca (R84, R119); R80 e R115 controllano solo il
     * formato e lasciano il valore vuoto a R200.
     */
    @Test
    @DisplayName("uniqueId rules split presence, empty value and format")
    void uniqueIdRulesSplitPresenceEmptyAndFormat() throws Exception {
        for (SOAPPart emptyValue : sme.mutate(getOriginalDocument(), XDSFaultEnum.R200)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R80.getAssertion()).evaluate(emptyValue).getOutput(), "R80");
            assertTrue(applicationContext.getBean(XDSFaultEnum.R115.getAssertion()).evaluate(emptyValue).getOutput(), "R115");
        }
        for (it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum missing : List.of(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID)) {
            SOAPPart document = getOriginalDocument();
            xPathUtility.remove(document, missing);
            assertTrue(applicationContext.getBean(XDSFaultEnum.R200.getAssertion()).evaluate(document).getOutput(),
                    "R200: con l'ExternalIdentifier assente (" + missing + ") la regola deve passare");
        }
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
    @DisplayName("R226 Attack")
    void r226Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R226);
        checkShield(poisonedClones, XDSFaultEnum.R226);
    }

    /**
     * R226 si applica solo agli erogati di SistemaTS (typeCode 60593-1 o 81223-0): passa sugli altri documenti, su
     * SistemaTS con un typeCode non erogato e sull'erogato che ha la referenceIdList.
     */
    @Test
    @DisplayName("R226 passes when not applicable or when referenceIdList is present")
    void r226PassesWhenNotApplicableOrPresent() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R226.getAssertion());
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        assertTrue(assertion.evaluate(getOriginalDocument()).getOutput(), "R226: documento non SistemaTS");

        SOAPPart sistemaTsNotErogato = getOriginalDocument();
        shieldXPath.setAttribute(sistemaTsNotErogato, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_FACILITY_CODE_CLASSIFICATION, "nodeRepresentation", "SistemaTS");
        assertTrue(assertion.evaluate(sistemaTsNotErogato).getOutput(), "R226: SistemaTS con typeCode non erogato");

        for (SOAPPart erogato : sme.mutate(getOriginalDocument(), XDSFaultEnum.R226)) {
            org.w3c.dom.Element extrinsicObject = (org.w3c.dom.Element) xPathUtility.extractNodes(erogato,
                    it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
            org.w3c.dom.NodeList existing = xPathUtility.extractNodes(erogato, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_REFERENCE_ID_LIST);
            for (int i = existing.getLength() - 1; i >= 0; i--) {
                existing.item(i).getParentNode().removeChild(existing.item(i));
            }
            String ns = extrinsicObject.getNamespaceURI();
            org.w3c.dom.Element slot = erogato.createElementNS(ns, "Slot");
            slot.setAttribute("name", "urn:ihe:iti:xds:2013:referenceIdList");
            org.w3c.dom.Element valueList = erogato.createElementNS(ns, "ValueList");
            org.w3c.dom.Element value = erogato.createElementNS(ns, "Value");
            value.setTextContent("1200A4000000001^^^&2.16.840.1.113883.2.9.4.3.8&ISO^urn:ihe:iti:xds:2013:order");
            valueList.appendChild(value);
            slot.appendChild(valueList);
            extrinsicObject.insertBefore(slot, extrinsicObject.getFirstChild());
            assertTrue(assertion.evaluate(erogato).getOutput(), "R226: erogato SistemaTS con referenceIdList");
            assertDoesNotThrow(() -> shieldAssertionEngine.validate(erogato), "erogato SistemaTS con referenceIdList");
        }
    }

    @Test
    @DisplayName("R227 Attack")
    void r227Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R227);
        checkShield(poisonedClones, XDSFaultEnum.R227);
    }

    /**
     * R227: un documento V con P99 o P00 passa, un documento N o R senza P99/P00 passa, e nell'aggiornamento V1
     * (HasMember con PreviousVersion) la regola non si applica.
     */
    @Test
    @DisplayName("R227 passes for coherent confidentialityCode and eventCodeList and on updates")
    void r227PassesWhenCoherentOrUpdate() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R227.getAssertion());
        it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath =
                applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport.class);
        assertTrue(assertion.evaluate(getOriginalDocument()).getOutput(), "R227: V con P99");

        for (String code : List.of("N", "R")) {
            SOAPPart notRestricted = getOriginalDocument();
            shieldXPath.setAttribute(notRestricted, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION, "nodeRepresentation", code);
            assertTrue(assertion.evaluate(notRestricted).getOutput(), "R227: " + code + " con P99");
        }

        for (SOAPPart incoherent : sme.mutate(getOriginalDocument(), XDSFaultEnum.R227)) {
            org.w3c.dom.Element association = (org.w3c.dom.Element) xPathUtility.extractNodes(incoherent,
                    it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION).item(0);
            String ns = association.getNamespaceURI();
            org.w3c.dom.Element slot = incoherent.createElementNS(ns, "Slot");
            slot.setAttribute("name", "PreviousVersion");
            org.w3c.dom.Element valueList = incoherent.createElementNS(ns, "ValueList");
            org.w3c.dom.Element value = incoherent.createElementNS(ns, "Value");
            value.setTextContent("1");
            valueList.appendChild(value);
            slot.appendChild(valueList);
            association.appendChild(slot);
            assertTrue(assertion.evaluate(incoherent).getOutput(), "R227: nell'aggiornamento V1 la regola non si applica");
        }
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

    @Test
    @DisplayName("R232 Attack")
    void r232Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R232);
        checkShield(poisonedClones, XDSFaultEnum.R232);
    }

    @Test
    @DisplayName("R233 Attack")
    void r233Attack() throws Exception {
        SOAPPart original = getOriginalDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.R233);
        checkShield(poisonedClones, XDSFaultEnum.R233);
    }

    /**
     * R233 controlla solo il formato id^vendor^version, non il contenuto delle componenti; lo slot assente e il valore
     * vuoto sono di R230, che a sua volta non controlla il formato.
     */
    @Test
    @DisplayName("R230 and R233 split presence and format of SubjectApplication")
    void r230AndR233SplitPresenceAndFormat() throws Exception {
        var r233 = applicationContext.getBean(XDSFaultEnum.R233.getAssertion());
        for (String value : List.of("GTW^GATEWAY^R2", "GipoNext^DOCPLANNER^5.114", "a b^c-d^1.0.0", "")) {
            SOAPPart document = getOriginalDocument();
            xPathUtility.injectText(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION_VALUES, value);
            assertTrue(r233.evaluate(document).getOutput(), "R233: '" + value + "' deve passare");
        }
        SOAPPart withoutSlot = getOriginalDocument();
        xPathUtility.remove(withoutSlot, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION);
        assertTrue(r233.evaluate(withoutSlot).getOutput(), "R233: con lo slot assente la regola deve passare");
        for (SOAPPart wrongFormat : sme.mutate(getOriginalDocument(), XDSFaultEnum.R233)) {
            assertTrue(applicationContext.getBean(XDSFaultEnum.R230.getAssertion()).evaluate(wrongFormat).getOutput(),
                    "R230: il formato è compito di R233");
        }
    }

    /**
     * R232 accetta i due valori della Tabella 2.22-1 dell'affinity domain e lascia lo slot assente o vuoto a R229.
     */
    @Test
    @DisplayName("R232 accepts both documentSigned values of the affinity domain")
    void r232AcceptsBothValues() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.R232.getAssertion());
        for (String value : List.of("true^Documento firmato", "false^Documento non firmato", "")) {
            SOAPPart document = getOriginalDocument();
            xPathUtility.injectText(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_DOCUMENT_SIGNED_VALUES, value);
            assertTrue(assertion.evaluate(document).getOutput(), "R232: '" + value + "' deve passare");
        }
        SOAPPart withoutSlot = getOriginalDocument();
        xPathUtility.remove(withoutSlot, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_DE_SLOT_DOCUMENT_SIGNED);
        assertTrue(assertion.evaluate(withoutSlot).getOutput(), "R232: con lo slot assente la regola deve passare");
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
    @DisplayName("Q15 Attack")
    void q15Attack() throws Exception {
        SOAPPart original = getOriginalQueryDocument();
        List<SOAPPart> poisonedClones = sme.mutate(original, XDSFaultEnum.Q15);
        checkShield(poisonedClones, XDSFaultEnum.Q15);
    }

    /** Q15 controlla l'homeCommunityId della query solo se è presente: passa se manca o se è un URN OID. */
    @Test
    @DisplayName("Q15 passes when homeCommunityId is absent or a valid urn:oid")
    void q15PassesWhenHomeAbsentOrValid() throws Exception {
        var assertion = applicationContext.getBean(XDSFaultEnum.Q15.getAssertion());
        SOAPPart withoutHome = getOriginalQueryDocument();
        assertEquals("", xPathUtility.extract(withoutHome, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_HOME));
        assertTrue(assertion.evaluate(withoutHome).getOutput(), "Q15: homeCommunityId assente");
        SOAPPart withHome = getOriginalQueryDocument();
        applicationContext.getBean(it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QueryPoisonSupport.class)
                .setAdhocQueryAttribute(withHome, "home", "urn:oid:2.16.840.1.113883.2.9.4.3.8");
        assertTrue(assertion.evaluate(withHome).getOutput(), "Q15: homeCommunityId urn:oid valido");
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

    // ===== Ambito delle regole per tipo di richiesta =====

    @Test
    @DisplayName("Shield validate passes on registration, query and delete")
    void validatePassesOnEveryRequestType() {
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(getOriginalDocument()), "registrazione");
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(getOriginalQueryDocument()), "query");
        assertDoesNotThrow(() -> shieldAssertionEngine.validate(getOriginalDeleteDocument()), "cancellazione");
    }

    @Test
    @DisplayName("Rules are selected by request type")
    void rulesAreSelectedByRequestType() {
        List<XDSFaultEnum> register = shieldAssertionEngine.rulesFor(getOriginalDocument());
        List<XDSFaultEnum> query = shieldAssertionEngine.rulesFor(getOriginalQueryDocument());
        List<XDSFaultEnum> delete = shieldAssertionEngine.rulesFor(getOriginalDeleteDocument());

        // header SAML: su ogni richiesta
        for (XDSFaultEnum header : List.of(XDSFaultEnum.PIT1, XDSFaultEnum.PIT13, XDSFaultEnum.PFC5)) {
            assertTrue(register.contains(header) && query.contains(header) && delete.contains(header), header.name());
        }
        // body di registrazione ed eccezioni: solo sulla registrazione
        for (XDSFaultEnum submit : List.of(XDSFaultEnum.R3, XDSFaultEnum.R11, XDSFaultEnum.PIT51,
                XDSFaultEnum.PFA7, XDSFaultEnum.PFA8, XDSFaultEnum.PFA15)) {
            assertTrue(register.contains(submit), submit.name());
            assertFalse(query.contains(submit) || delete.contains(submit), submit.name());
        }
        // query e cancellazione: solo sul proprio tipo di richiesta
        assertTrue(query.contains(XDSFaultEnum.Q1) && !register.contains(XDSFaultEnum.Q1) && !delete.contains(XDSFaultEnum.Q1));
        assertTrue(delete.contains(XDSFaultEnum.D1) && !register.contains(XDSFaultEnum.D1) && !query.contains(XDSFaultEnum.D1));
    }

    @Test
    @DisplayName("wsa:Action of each fixture maps to its operation")
    void actionMapsToOperation() {
        assertEquals(java.util.Optional.of(ShieldOperationEnum.REGISTER), shieldAssertionEngine.operationOf(getOriginalDocument()));
        assertEquals(java.util.Optional.of(ShieldOperationEnum.QUERY), shieldAssertionEngine.operationOf(getOriginalQueryDocument()));
        assertEquals(java.util.Optional.of(ShieldOperationEnum.DELETE), shieldAssertionEngine.operationOf(getOriginalDeleteDocument()));
        for (ShieldOperationEnum operation : ShieldOperationEnum.values()) {
            assertEquals(java.util.Optional.of(operation), ShieldOperationEnum.fromAction(operation.getAction()), operation.name());
        }
        assertTrue(ShieldOperationEnum.fromAction("urn:ihe:iti:azione:sconosciuta").isEmpty());
    }

    @Test
    @DisplayName("Rules run only on the operations they declare")
    void rulesRunOnlyOnDeclaredOperations() {
        for (ShieldOperationEnum operation : ShieldOperationEnum.values()) {
            List<XDSFaultEnum> rules = shieldAssertionEngine.rulesFor(operation);
            for (XDSFaultEnum fault : XDSFaultEnum.values()) {
                assertEquals(fault.getOperations().contains(operation), rules.contains(fault), fault + " su " + operation);
            }
        }
    }

    /**
     * Le regole disattivate non vengono eseguite dallo shield, ma la loro assertion deve restare corretta, così da
     * poterle attivare aggiungendo le operazioni: il documento originale deve passare e ogni poison deve essere
     * rilevato, valutando l'assertion direttamente.
     */
    @Test
    @Disabled("Regole disattivate: da riattivare insieme alle regole (es. homeCommunityId)")
    @DisplayName("Disabled rules are ready to be enabled")
    void disabledRulesAreReadyToBeEnabled() throws Exception {
        SOAPPart original = getOriginalDocument();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (!fault.isDisabled()) {
                continue;
            }
            it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.AbstractShieldAssertion assertion =
                    applicationContext.getBean(fault.getAssertion());
            assertTrue(assertion.evaluate(original).getOutput(), fault + ": il documento originale non supera la regola");
            for (SOAPPart poisoned : sme.mutate(original, fault)) {
                assertFalse(assertion.evaluate(poisoned).getOutput(), fault + ": il poison non viene rilevato dalla regola");
            }
        }
    }

    @Test
    @DisplayName("Disabled rules are never run")
    void disabledRulesAreNeverRun() {
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            assertEquals(fault.getOperations().isEmpty(), fault.isDisabled(), fault.name());
            if (!fault.isDisabled()) {
                continue;
            }
            for (ShieldOperationEnum operation : ShieldOperationEnum.values()) {
                assertFalse(shieldAssertionEngine.rulesFor(operation).contains(fault), fault + " su " + operation);
            }
        }
        log.info("Regole disattivate: " + java.util.Arrays.stream(XDSFaultEnum.values()).filter(XDSFaultEnum::isDisabled).toList());
    }

    @Test
    @DisplayName("Unknown wsa:Action evaluates only the rules common to every request")
    void unknownActionEvaluatesOnlyCommonRules() throws Exception {
        SOAPPart document = getOriginalDocument();
        xPathUtility.injectText(document, it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum.SHIELD_WSA_ACTION,
                "urn:ihe:iti:azione:sconosciuta");
        List<XDSFaultEnum> rules = shieldAssertionEngine.rulesFor(document);
        assertFalse(rules.isEmpty());
        for (XDSFaultEnum fault : rules) {
            assertTrue(fault.getOperations().containsAll(java.util.EnumSet.allOf(ShieldOperationEnum.class)), fault.name());
        }
        assertFalse(rules.contains(XDSFaultEnum.R3));
    }

    /**
     * Ogni regola viene valutata sul documento originale di ciascun tipo di richiesta a cui si applica
     * ({@link XDSFaultEnum#getOperations()}): le regole dell'header SAML su registrazione, query e cancellazione, le
     * regole di registrazione su soap-request.xml, quelle di query su soap-query-request.xml e quelle di cancellazione
     * su soap-delete-request.xml. I documenti originali sono validi, quindi ogni regola deve passare.
     */
    @Test
    @DisplayName("Original documents pass every rule of their request type")
    void originalDocumentPassesEveryRule() throws Exception {
        java.util.Map<ShieldOperationEnum, SOAPPart> originals = originalDocuments();
        int evaluations = 0;
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            for (ShieldOperationEnum operation : fault.getOperations()) {
                SOAPPart original = originals.get(operation);
                if (original == null) {
                    continue; // nessun documento originale per questo tipo di richiesta (UPDATE)
                }
                AssertionResultDto result = applicationContext.getBean(fault.getAssertion()).evaluate(original);
                assertTrue(result.getOutput(), fault + ": il documento originale di " + operation + " non supera la regola");
                evaluations++;
            }
        }
        log.info("Regole valutate sui documenti originali: " + evaluations);
    }

    @Test
    @DisplayName("Open Fire")
    void openfire() throws Exception {

    	Integer counter = 0;
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (fault.isDisabled()) {
                continue; // regola disattivata: non viene eseguita
            }

            List<SOAPPart> poisonedClones = sme.mutate(getOriginalDocument(fault), fault);

        	counter += checkShield(poisonedClones, fault);

        }
        
        log.info("FAULT FIRED: " + XDSFaultEnum.values().length + " FAULT REFLECTED: " + counter);
    }

	private Integer checkShield(List<SOAPPart> poisonedClones, XDSFaultEnum fault) {
        // Regola disattivata: non viene eseguita, quindi il suo test viene saltato.
        org.junit.jupiter.api.Assumptions.assumeFalse(fault.isDisabled(), fault + " è disattivata");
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

            // Test con l'intero shield, come in produzione: il messaggio passa dall'handler di invio, che esegue tutte
            // le regole del tipo di richiesta nell'ordine di XDSFaultEnum e si ferma alla prima che fallisce.
            // Deve essere bloccato proprio dalla regola del test.
            XDSFaultEnum firstFired = firstFiredByShield(poisonedClone);
            if (firstFired != fault) {
                String message = fault + " poison " + counter + ": lo shield completo restituisce " + firstFired;
                if (EXCLUSIVE_CHECK_STRICT) {
                    org.junit.jupiter.api.Assertions.fail(message);
                }
                log.warn("SHIELD ORDINE: " + message);
            } else {
                log.info("Shield (completo) block attack: " + firstFired);
            }

            log.info("=============================");
        }
		return counter;
	}

    /**
     * Controllo con lo shield completo: se {@code true} (default) il test fallisce quando il messaggio avvelenato viene
     * bloccato da una regola diversa da quella del test; con {@code -Dshield.exclusive.check=warn} viene solo
     * segnalato nel log ({@code SHIELD ORDINE}).
     */
    private static final boolean EXCLUSIVE_CHECK_STRICT =
            !"warn".equalsIgnoreCase(System.getProperty("shield.exclusive.check", "strict"));

    /**
     * Regola con cui lo shield completo blocca il messaggio: il messaggio viene inviato con {@code sendRawData}, il cui
     * handler esegue tutte le regole come in produzione. {@code null} se nessuna regola lo blocca.
     */
    private XDSFaultEnum firstFiredByShield(SOAPPart poisoned) {
        try {
            client.sendRawData(poisoned);
        } catch (Exception ex) {
            for (Object throwable : ExceptionUtils.getThrowableList(ex)) {
                if (throwable instanceof ShieldException shieldException) {
                    return shieldException.getFault();
                }
            }
            return null;
        }
        return null;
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

    /**
     * Documento originale per ogni tipo di richiesta. L'aggiornamento (UPDATE) non ha un documento proprio: le sue
     * regole sono le stesse della registrazione e vengono verificate su soap-request.xml.
     */
    private java.util.Map<ShieldOperationEnum, SOAPPart> originalDocuments() {
        java.util.Map<ShieldOperationEnum, SOAPPart> out = new java.util.EnumMap<>(ShieldOperationEnum.class);
        out.put(ShieldOperationEnum.REGISTER, getOriginalDocument());
        out.put(ShieldOperationEnum.QUERY, getOriginalQueryDocument());
        out.put(ShieldOperationEnum.DELETE, getOriginalDeleteDocument());
        return out;
    }

    /**
     * Documento di partenza per i poison della regola, scelto in base al suo ambito: registrazione se la regola si
     * applica alla registrazione (header SAML e body di registrazione), altrimenti query o cancellazione.
     */
    private SOAPPart getOriginalDocument(XDSFaultEnum fault) {
        if (fault.appliesTo(ShieldOperationEnum.REGISTER)) {
            return getOriginalDocument();
        }
        if (fault.appliesTo(ShieldOperationEnum.QUERY)) {
            return getOriginalQueryDocument();
        }
        return getOriginalDeleteDocument();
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
