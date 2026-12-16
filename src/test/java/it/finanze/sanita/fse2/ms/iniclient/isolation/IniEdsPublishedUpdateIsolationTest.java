/* SPDX-License-Identifier: AGPL-3.0-or-later */
package it.finanze.sanita.fse2.ms.iniclient.isolation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import it.finanze.sanita.fse2.ms.iniclient.TestUtility;
import it.finanze.sanita.fse2.ms.iniclient.client.IIniClient;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTPayloadDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTTokenDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateEdsPublishedRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.enums.ActionEnumType;
import it.finanze.sanita.fse2.ms.iniclient.logging.LoggerHelper;
import it.finanze.sanita.fse2.ms.iniclient.repository.mongo.impl.IniInvocationRepo;
import it.finanze.sanita.fse2.ms.iniclient.service.IConfigSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.impl.IniInvocationSRV;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.SamlHeaderBuilderUtility;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.query._3.AdhocQueryResponse;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.AssociationType1;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExtrinsicObjectType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.RegistryPackageType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.SlotType1;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryError;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryErrorList;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryResponseType;

/** ITI-57 that updates only the urn:ita:fse:2025:EDSpublished metadata. */
@Tag("ISOLATION")
@ActiveProfiles("ISOLATION")
@SpringJUnitConfig(IniInvocationSRV.class)
class IniEdsPublishedUpdateIsolationTest {

    private static final String EDS = "urn:ita:fse:2025:EDSpublished";
    private static final String WARNING = "urn:oasis:names:tc:ebxml-regrep:ErrorSeverityType:Warning";

    @Autowired private IniInvocationSRV service;
    @MockitoBean private IIniClient client;
    @MockitoBean private IniInvocationRepo repository;
    @MockitoBean private IConfigSRV configuration;
    @MockitoBean private LoggerHelper logger;
    @MockitoBean private SamlHeaderBuilderUtility headers;

    private UpdateEdsPublishedRequestDTO request(String value) {
        var payload = new JWTPayloadDTO();
        payload.setSub("RSSMRA22A01A399Z^^^&2.16.840.1.113883.2.9.4.3.2&ISO");
        payload.setPerson_id("RSSMRA22A01A399Z^^^&2.16.840.1.113883.2.9.4.3.2&ISO");
        payload.setSubject_organization_id("120");
        payload.setAction_id("CREATE");
        payload.setPurpose_of_use("TREATMENT");
        var out = new UpdateEdsPublishedRequestDTO();
        out.setToken(payload);
        out.setWorkflowInstanceId("workflow");
        out.setEdsPublished(value);
        return out;
    }

    private AdhocQueryResponse leafClass(String currentEdsPublished) throws Exception {
        AdhocQueryResponse response = TestUtility.mockQueryResponse();
        if (currentEdsPublished != null) {
            ExtrinsicObjectType document = extrinsic(response.getRegistryObjectList().getIdentifiable().stream().map(e -> (Object) e.getValue()).toList());
            var slot = new SlotType1();
            slot.setName(EDS);
            var values = new oasis.names.tc.ebxml_regrep.xsd.rim._3.ValueListType();
            values.getValue().add(currentEdsPublished);
            slot.setValueList(values);
            document.getSlot().add(slot);
        }
        when(client.getReferenceMetadata(eq("idDoc"), anyString(), any(JWTTokenDTO.class), eq("workflow"))).thenReturn(response);
        return response;
    }

    private static ExtrinsicObjectType extrinsic(List<Object> objects) {
        return objects.stream().filter(ExtrinsicObjectType.class::isInstance).map(ExtrinsicObjectType.class::cast).findFirst().orElseThrow();
    }

    private static List<String> slotValues(ExtrinsicObjectType document, String name) {
        return document.getSlot().stream().filter(s -> name.equals(s.getName())).flatMap(s -> s.getValueList().getValue().stream()).toList();
    }

    private SubmitObjectsRequest sentRequest() {
        var captor = ArgumentCaptor.forClass(SubmitObjectsRequest.class);
        verify(client).sendUpdateV2Data(captor.capture(), any(), eq("workflow"), any());
        return captor.getValue();
    }

    private static RegistryResponseType registry(String severity) {
        var response = new RegistryResponseType();
        if (severity != null) {
            var errors = new RegistryErrorList();
            var error = new RegistryError();
            error.setSeverity(severity);
            error.setErrorCode("XDSRegistryError");
            error.setCodeContext("R221 - Wrong version");
            errors.getRegistryError().add(error);
            response.setRegistryErrorList(errors);
        }
        return response;
    }

    @ParameterizedTest @ValueSource(strings = {"absent", "FALSE", "TRUE"})
    void onlyEdsPublishedChangesAndEveryOtherSlotIsKept(String current) throws Exception {
        AdhocQueryResponse response = leafClass("absent".equals(current) ? null : current);
        ExtrinsicObjectType original = extrinsic(response.getRegistryObjectList().getIdentifiable().stream().map(e -> (Object) e.getValue()).toList());
        List<String> otherSlotsBefore = original.getSlot().stream().map(SlotType1::getName).filter(n -> !EDS.equals(n)).toList();
        int classificationsBefore = original.getClassification().size();
        String versionBefore = original.getVersionInfo().getVersionName();
        when(client.sendUpdateV2Data(any(), any(), any(), any())).thenReturn(registry(null));

        var actual = service.updateEdsPublished("idDoc", request("TRUE"));

        assertTrue(actual.getEsito());
        SubmitObjectsRequest sent = sentRequest();
        List<Object> objects = sent.getRegistryObjectList().getIdentifiable().stream().map(e -> (Object) e.getValue()).toList();
        ExtrinsicObjectType document = extrinsic(objects);
        assertEquals(List.of("TRUE"), slotValues(document, EDS), "EDSpublished must be set to TRUE exactly once");
        assertEquals(otherSlotsBefore, document.getSlot().stream().map(SlotType1::getName).filter(n -> !EDS.equals(n)).toList(),
                "all the other slots must be sent back unchanged");
        assertEquals(classificationsBefore, document.getClassification().size());
        assertEquals("Document1", document.getId());
        assertEquals("urn:uuid:edd543a5-5c41-48d3-b2f7-4b3a2e6692d7", document.getLid());
        assertEquals(1, objects.stream().filter(RegistryPackageType.class::isInstance).count(), "a new SubmissionSet is sent");
        AssociationType1 association = objects.stream().filter(AssociationType1.class::isInstance).map(AssociationType1.class::cast).findFirst().orElseThrow();
        assertEquals("urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember", association.getAssociationType());
        assertEquals(List.of(versionBefore), association.getSlot().stream().filter(s -> "PreviousVersion".equals(s.getName()))
                .flatMap(s -> s.getValueList().getValue().stream()).toList());
    }

    @Test
    void theUpdateIsSentAsItiFiftySevenWithUpdateAction() throws Exception {
        leafClass(null);
        when(client.sendUpdateV2Data(any(), any(), any(), any())).thenReturn(registry(null));
        service.updateEdsPublished("idDoc", request("TRUE"));
        var token = ArgumentCaptor.forClass(JWTTokenDTO.class);
        verify(client).sendUpdateV2Data(any(), token.capture(), eq("workflow"), any());
        assertEquals(ActionEnumType.UPDATE_V2.getActionId(), token.getValue().getPayload().getAction_id());
        assertEquals(ActionEnumType.UPDATE_V2.getPurposeOfUse(), token.getValue().getPayload().getPurpose_of_use());
        verify(client, never()).sendUpdateData(any(), any(), any(), any());
    }

    @Test
    void iniWarningsAreAcceptedButErrorsAreReturnedWithoutException() throws Exception {
        leafClass(null);
        when(client.sendUpdateV2Data(any(), any(), any(), any())).thenReturn(registry(WARNING));
        assertTrue(service.updateEdsPublished("idDoc", request("TRUE")).getEsito());

        when(client.sendUpdateV2Data(any(), any(), any(), any())).thenReturn(registry("urn:oasis:names:tc:ebxml-regrep:ErrorSeverityType:Error"));
        var actual = service.updateEdsPublished("idDoc", request("TRUE"));
        assertFalse(actual.getEsito());
        assertTrue(actual.getMessage().contains("R221 - Wrong version"), actual.getMessage());
    }

    @Test
    void networkErrorsAndMissingDocumentsAreReturnedWithoutException() throws Exception {
        leafClass(null);
        when(client.sendUpdateV2Data(any(), any(), any(), any())).thenThrow(new javax.xml.ws.WebServiceException(new java.net.ConnectException("refused")));
        var transport = service.updateEdsPublished("idDoc", request("TRUE"));
        assertFalse(transport.getEsito());
        assertTrue(transport.getMessage().startsWith(IniInvocationSRV.EDS_PUBLISHED_TRANSPORT_ERROR + ": "), transport.getMessage());

        var empty = new AdhocQueryResponse();
        empty.setRegistryObjectList(new oasis.names.tc.ebxml_regrep.xsd.rim._3.RegistryObjectListType());
        when(client.getReferenceMetadata(eq("idDoc"), anyString(), any(JWTTokenDTO.class), eq("workflow"))).thenReturn(empty);
        var missing = service.updateEdsPublished("idDoc", request("TRUE"));
        assertFalse(missing.getEsito());
        assertTrue(missing.getMessage().contains("Metadati non trovati"), missing.getMessage());
    }
}
