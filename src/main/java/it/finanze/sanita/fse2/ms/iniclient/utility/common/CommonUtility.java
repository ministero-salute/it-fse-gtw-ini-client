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
package it.finanze.sanita.fse2.ms.iniclient.utility.common;

import static it.finanze.sanita.fse2.ms.iniclient.utility.common.SamlBodyBuilderCommonUtility.buildSlotObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import javax.xml.bind.JAXBElement;

import org.bson.Document;
import org.springframework.util.CollectionUtils;

import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import it.finanze.sanita.fse2.ms.iniclient.dto.AuthorSlotDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DeleteRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentEntryDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentTreeDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTPayloadDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.SubmissionSetEntryDTO;
import it.finanze.sanita.fse2.ms.iniclient.enums.ClassificationEnum;
import it.finanze.sanita.fse2.ms.iniclient.enums.DocumentTypeEnum;
import it.finanze.sanita.fse2.ms.iniclient.enums.ExternalIdentifierEnum;
import it.finanze.sanita.fse2.ms.iniclient.utility.JsonUtility;
import lombok.extern.slf4j.Slf4j;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.query._3.AdhocQueryResponse;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ClassificationType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExternalIdentifierType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExtrinsicObjectType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.IdentifiableType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.LocalizedStringType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.SlotType1;

@Slf4j
public class CommonUtility {

    private CommonUtility() {}

    /**
     *
     * @param documentEntry
     * @return
     */
    public static DocumentEntryDTO extractDocumentEntry(Document documentEntry) {
        return JsonUtility.clone(documentEntry, DocumentEntryDTO.class);
    }

    /**
     *
     * @param submissionSetEntry
     * @return
     */
    public static SubmissionSetEntryDTO extractSubmissionSetEntry(Document submissionSetEntry) {
        return JsonUtility.clone(submissionSetEntry, SubmissionSetEntryDTO.class);
    }

    /**
     * Build JWT payload for delete request
     * @param deleteRequestDTO
     * @return
     */
    public static JWTPayloadDTO buildJwtPayloadFromDeleteRequest(DeleteRequestDTO deleteRequestDTO) {
		log.debug("Build payload information");
		return JWTPayloadDTO.builder()
				.attachment_hash(null)
				.aud(null)
				.exp(0)
				.iat(0)
				.jti(null)
				.action_id(deleteRequestDTO.getAction_id())
				.patient_consent(deleteRequestDTO.getPatient_consent())
				.iss(deleteRequestDTO.getIss())
				.locality(deleteRequestDTO.getLocality())
				.person_id(deleteRequestDTO.getPerson_id())
				.purpose_of_use(deleteRequestDTO.getPurpose_of_use())
				.resource_hl7_type(deleteRequestDTO.getResource_hl7_type())
				.sub(deleteRequestDTO.getSub())
				.subject_organization(deleteRequestDTO.getSubject_organization())
				.subject_organization_id(deleteRequestDTO.getSubject_organization_id())
				.subject_role(deleteRequestDTO.getSubject_role())
				.subject_application_id(deleteRequestDTO.getSubject_application_id())
				.subject_application_vendor(deleteRequestDTO.getSubject_application_vendor())
				.subject_application_version(deleteRequestDTO.getSubject_application_version())
				.build();
	}
 
  
    /**
     * Extract subject Role from token
     * 
     * @param documentTreeDTO
     * @return subject fiscal code of JWT
     */
    public static String extractFiscalCodeFromDocumentTree(DocumentTreeDTO documentTreeDTO) {
        String subjectFiscalCode = Constants.IniClientConstants.JWT_MISSING_SUBJECT;
        if (documentTreeDTO != null) {
            Document payload = (Document) documentTreeDTO.getTokenEntry().get("payload");
            if (payload != null) {
                subjectFiscalCode = extractFiscalCodeFromJwtSub(payload.getString("sub"));
            }
        }

        return subjectFiscalCode;
    }

    public static String extractFiscalCodeFromJwtSub(final String sub) {
		String subjectFiscalCode = Constants.IniClientConstants.JWT_MISSING_SUBJECT;
        try {
            final String [] chunks = sub.split("&");
    
            // Checking if the system is MEF, in that case the fiscal code is the first element of the array
            if (chunks.length > 1 && Constants.OIDS.OID_MEF.equals(chunks[1])) {
                subjectFiscalCode = chunks[0].split("\\^\\^\\^")[0];
            }
        } catch (Exception e) {
            log.warn("Error extracting fiscal code from JWT sub: {}", e.getMessage());
            subjectFiscalCode = Constants.IniClientConstants.JWT_MISSING_SUBJECT;
        }
		return subjectFiscalCode;
	}

    /**
     * Extract document type from db entity
     * @param documentTreeDTO
     * @return
     */
    public static String extractDocumentType(DocumentTreeDTO documentTreeDTO) {
    	String documentType = Constants.IniClientConstants.MISSING_DOC_TYPE_PLACEHOLDER;

    	if (documentTreeDTO != null) {
    		Optional<Document> documentEntry = Optional.of(documentTreeDTO.getDocumentEntry());
    		if (documentEntry.get().getString("typeCode") != null) {
    			DocumentTypeEnum normalizedDocumentType = DocumentTypeEnum.getByCode(documentEntry.get().getString("typeCode"));
    			if (normalizedDocumentType != null) {
    				documentType = normalizedDocumentType.getDocumentType();
    			} else {
    				documentType = documentEntry.get().getString("typeCodeName");
    			}
    		}
    	}

    	return documentType;
    }

    /**
     * Check metadata existence
     * @param queryResponse
     * @return
     */
    public static boolean checkMetadata(AdhocQueryResponse queryResponse) {
        return queryResponse != null && queryResponse.getRegistryObjectList() != null && !CollectionUtils.isEmpty(queryResponse.getRegistryObjectList().getIdentifiable());
    }

    /**
     * Estrae l'identificativo documento (XDSDocumentEntry.uniqueId) dall'ExtrinsicObject della richiesta di update.
     * Usato solo per la tracciatura: restituisce null se il dato non è presente, senza sollevare eccezioni.
     * @param request richiesta di update già deserializzata da marshallData
     * @return idDoc oppure null
     */
    public static String extractUniqueIdFromSubmitObjectsRequest(SubmitObjectsRequest request) {
        try {
            if (request == null || request.getRegistryObjectList() == null) {
                return null;
            }
            return request.getRegistryObjectList().getIdentifiable().stream()
                    .filter(Objects::nonNull)
                    .map(JAXBElement::getValue)
                    .filter(ExtrinsicObjectType.class::isInstance)
                    .map(ExtrinsicObjectType.class::cast)
                    .flatMap(extrinsicObject -> extrinsicObject.getExternalIdentifier().stream())
                    .filter(Objects::nonNull)
                    .filter(externalIdentifier -> ExternalIdentifierEnum.UnIQUE_ID.getClassificationScheme().equals(externalIdentifier.getIdentificationScheme()))
                    .map(ExternalIdentifierType::getValue)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            log.warn("Impossibile estrarre uniqueId dalla richiesta di update per il log", e);
            return null;
        }
    }

    /**
     * Extract document type from query response
     * @param queryResponse
     * @return
     */
    public static String extractDocumentTypeFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                List<ClassificationType> classificationObjectList = extrinsicObject.getClassification();
                Optional<ClassificationType> optTypeCodeClassificationObject = classificationObjectList
                        .stream()
                        .filter(classificationType -> classificationType.getClassificationScheme().equals("urn:uuid:f0306f51-975f-434e-a61c-c59651d33983"))
                        .findFirst();
                if (optTypeCodeClassificationObject.isPresent()) {
                    Optional<LocalizedStringType> typeCodeName = optTypeCodeClassificationObject.get()
                            .getName().getLocalizedString().stream().findFirst();
                    return typeCodeName.isPresent()? typeCodeName.get().getValue() : Constants.IniClientConstants.MISSING_DOC_TYPE_PLACEHOLDER;
                }
            }
        }
        return Constants.IniClientConstants.MISSING_DOC_TYPE_PLACEHOLDER;
    }

    /**
     * Extract the resource_hl7_type value (typeCode nodeRepresentation + coding scheme OID) from the query response,
     * formatted as expected by the SAML "resource:hl7:type" attribute, e.g. "('34105-7^^2.16.840.1.113883.6.1')"
     * @param queryResponse
     * @return the formatted resource_hl7_type value, or null if the typeCode classification is not present
     */
    public static String extractResourceHl7TypeFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                List<ClassificationType> classificationObjectList = extrinsicObject.getClassification();
                Optional<ClassificationType> optTypeCodeClassificationObject = classificationObjectList
                        .stream()
                        .filter(classificationType -> classificationType.getClassificationScheme().equals(ClassificationEnum.TYPE_CODE.getClassificationScheme()))
                        .findFirst();
                if (optTypeCodeClassificationObject.isPresent()) {
                    String nodeRepresentation = optTypeCodeClassificationObject.get().getNodeRepresentation();
                    if (nodeRepresentation != null) {
                        return "('" + nodeRepresentation + "^^" + ClassificationEnum.TYPE_CODE.getCodingScheme() + "')";
                    }
                }
            }
        }
        return null;
    }

    /**
     * Extract the ClassCode value (nodeRepresentation of the ClassCode classification) from the query response.
     * <p>XDSDocumentEntry.classCode e' un codice mnemonico breve conforme al value set dell'Affinity Domain
     * (es. "LDO", "REF", "PRE" - vedi {@code TipoDocAltoLivEnum}), NON un codice LOINC: non va confuso con
     * il TypeCode (restituito da {@link #extractResourceHl7TypeFromQueryResponse(AdhocQueryResponse)}).
     * Da usare per rivalorizzare la Classification ClassCode nelle richieste di update verso INI (es.
     * oscuramento a catena).
     * @param queryResponse
     * @return il nodeRepresentation della classification ClassCode, o null se non presente
     */
    public static String extractClassCodeFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                List<ClassificationType> classificationObjectList = extrinsicObject.getClassification();
                Optional<ClassificationType> optClassCodeClassificationObject = classificationObjectList
                        .stream()
                        .filter(classificationType -> classificationType.getClassificationScheme().equals(ClassificationEnum.CLASS_CODE.getClassificationScheme()))
                        .findFirst();
                if (optClassCodeClassificationObject.isPresent()) {
                    return optClassCodeClassificationObject.get().getNodeRepresentation();
                }
            }
        }
        return null;
    }

    /**
     * Extract document type from query response
     * @param queryResponse
     * @return
     */
    public static String extractEdsPublishedFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
                    
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                
                Optional<SlotType1> edsPublishedSlot = extrinsicObject.getSlot().stream()
                        .filter(slot -> slot != null && "urn:ita:fse:2025:EDSpublished".equals(slot.getName()))
                        .findFirst();
                        
                if (edsPublishedSlot.isPresent() && edsPublishedSlot.get().getValueList() != null) {
                    List<String> values = edsPublishedSlot.get().getValueList().getValue();
                    if (values != null && !values.isEmpty()) {
                        return values.get(0); 
                    }
                }
            }
        }
        return "";
    }
    
    
    /**
     * Extract author institution from query response
     * @param queryResponse
     * @return
     */
    public static String extractAuthorInstitutionFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                List<ClassificationType> classificationObjectList = extrinsicObject.getClassification();
                Optional<ClassificationType> optAuthorClassificationObject = classificationObjectList.stream()
                        .filter(classificationType -> classificationType.getClassificationScheme().equals("urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d"))
                        .findFirst();
                if(optAuthorClassificationObject.isPresent()) {
                	List<SlotType1> authorSlots = optAuthorClassificationObject.get().getSlot();
                    Optional<SlotType1> authorInstitutionSlot = authorSlots.stream()
                            .filter(slot -> slot.getName().equals("authorInstitution"))
                            .findFirst();
                    if (authorInstitutionSlot.isPresent()) {
                        List<String> values = authorInstitutionSlot.get().getValueList().getValue();
                        if (!CollectionUtils.isEmpty(values)) {
                            return values.get(0);
                        }
                    }
                }
            }
        }
        return Constants.IniClientConstants.MISSING_AUTHOR_INSTITUTION_PLACEHOLDER;
    }
    
    // da AffinityDomain sembra non faccia parte di ClassificationScheme, quindi potrebbe essere uno slot esterno generico
    /**
     * Extract administrative request from query response
     * @param queryResponse
     * @return
     */
    public static List<String> extractAdministrativeRequestFromQueryResponse(AdhocQueryResponse queryResponse) {
        if (checkMetadata(queryResponse)) {
            List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
            Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
                    .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
                    .findFirst();
            if (optExtrinsicObject.isPresent()) {
                ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
                Optional<SlotType1> administrativeRequestSlot = extrinsicObject.getSlot().stream()
                		.filter(slot -> slot.getName().contains("administrativeRequest"))
                		.findFirst();
                if(administrativeRequestSlot.isPresent()) {
                	return administrativeRequestSlot.get().getValueList().getValue();
                }
            }
        }
        return new ArrayList<>();
    }
    
	   /**
	    * Restituisce il valore grezzo dello slot urn:ita:fse:2025:EDSpublished
	    * dal primo ExtrinsicObject nella risposta ITI-18 LeafClass.
	    * Ritorna "TRUE" se il documento fu pubblicato su EDS reale,
	    * "FALSE" se pubblicato in regime mock, null se lo slot è assente
	    * (documento pre-feature o risposta non contiene ExtrinsicObject).
	    */
	   public static String extractEdsPublishedSlotValue(AdhocQueryResponse queryResponse) {
	       if (checkMetadata(queryResponse)) {
	           List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(queryResponse.getRegistryObjectList().getIdentifiable());
	           Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
	                   .filter(e -> e.getValue() instanceof ExtrinsicObjectType)
	                   .findFirst();
	           if (optExtrinsicObject.isPresent()) {
	               ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
	               Optional<SlotType1> edsPublishedSlot = extrinsicObject.getSlot().stream()
	                       .filter(slot -> "urn:ita:fse:2025:EDSpublished".equals(slot.getName()))
	                       .findFirst();
	               if (edsPublishedSlot.isPresent()) {
	                   List<String> values = edsPublishedSlot.get().getValueList().getValue();
	                   if (!CollectionUtils.isEmpty(values)) {
	                       return values.get(0);
	                   }
	               }
	           }
	       }
	       return null;
	   }

	/**
	 * Builds a map of slot name → first slot value for all slots of the first ExtrinsicObject
	 * found in the query response. Useful for surfacing all remaining metadata fields to callers
	 * (e.g. "creationTime", "repositoryUniqueId", "languageCode", …).
	 *
	 * @param queryResponse the ITI-18 response
	 * @return ordered map slot-name → first-value; empty map if no ExtrinsicObject is present
	 */
	public static Map<String, String> extractSlotMetadataMap(AdhocQueryResponse queryResponse) {
		Map<String, String> metaMap = new LinkedHashMap<>();
		if (!checkMetadata(queryResponse)) {
			return metaMap;
		}
		queryResponse.getRegistryObjectList().getIdentifiable().stream()
			.map(JAXBElement::getValue)
			.filter(v -> v instanceof ExtrinsicObjectType)
			.findFirst()
			.ifPresent(v -> {
				for (SlotType1 slot : ((ExtrinsicObjectType) v).getSlot()) {
					if (slot.getValueList() != null && !slot.getValueList().getValue().isEmpty()) {
						metaMap.put(slot.getName(), slot.getValueList().getValue().get(0));
					}
				}
			});
		return metaMap;
	}

	public static AuthorSlotDTO buildAuthorSlot(final String authorRole, final String authorInstitution, final String authorPerson) {
		SlotType1 authorRoleSlot = buildSlotObject("authorRole", authorRole);
		SlotType1 authorInstitutionSlot = buildSlotObject("authorInstitution", authorInstitution);
		SlotType1 authorPersonSlot = buildSlotObject("authorPerson", authorPerson);
		return new AuthorSlotDTO(authorRoleSlot, authorInstitutionSlot, authorPersonSlot);
		
	}
}
