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
package it.finanze.sanita.fse2.ms.iniclient.controller.impl;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.xml.bind.JAXB;
import javax.xml.bind.JAXBElement;

import org.apache.commons.collections.CollectionUtils;
import org.bson.Document;
import org.bson.types.Binary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import it.finanze.sanita.fse2.ms.iniclient.config.IniCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoDatabaseCFG;
import it.finanze.sanita.fse2.ms.iniclient.config.mongo.MongoPropertiesCFG;
import it.finanze.sanita.fse2.ms.iniclient.controller.IIniOperationCTL;
import it.finanze.sanita.fse2.ms.iniclient.dto.DeleteRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentEntryDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentTreeDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.GetMergedMetadatiDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.GetMetadatiReqDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.GetReferenceReqDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.IniAuditsDto;
import it.finanze.sanita.fse2.ms.iniclient.dto.IniResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTTokenDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.MergedMetadatiRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateEdsPublishedRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateOscuramentoRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetDocumentMetadataResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetMergedMetadatiResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetMetadatiCrashProgramDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetMetadatiCrashProgramResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetMetadatiResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.IniTraceResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.LogTraceInfoDTO;
import it.finanze.sanita.fse2.ms.iniclient.enums.ProcessorOperationEnum;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.base.NotFoundException;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.IniEdsInvocationETY;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.IssuerETY;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.base.InputValidationException;
import it.finanze.sanita.fse2.ms.iniclient.utility.StringUtility;
import it.finanze.sanita.fse2.ms.iniclient.service.IAuditIniSrv;
import it.finanze.sanita.fse2.ms.iniclient.service.IIniInvocationMockedSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.IIniInvocationSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.IIssuerSRV;
import it.finanze.sanita.fse2.ms.iniclient.utility.JsonUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.RequestUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.CommonUtility;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.query._3.AdhocQueryResponse;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ClassificationType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExtrinsicObjectType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.IdentifiableType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.SlotType1;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryError;

/**
 * INI Publication controller.
 */
@Slf4j
@RestController
public class IniOperationCTL extends AbstractCTL implements IIniOperationCTL {

	@Autowired
	private IIniInvocationSRV iniInvocationSRV;

	@Autowired
	private IIniInvocationMockedSRV iniMockInvocationSRV;

	@Autowired
	private IIssuerSRV issuserSRV;

	@Autowired
	private IniCFG iniCFG;

	@Autowired
	private IAuditIniSrv auditIniSrv; 

	@Autowired
	private MongoDatabaseCFG mongoDbCfg;

	@Autowired
	private MongoPropertiesCFG mongoPropsCfg;

	@Value("${uar.client.mock-enable}")
	private boolean enableMockUar;

	@Override
	public IniTraceResponseDTO create(final String workflowInstanceId, HttpServletRequest request) {
		log.debug("Workflow instance id received:" + workflowInstanceId + ", calling ini invocation client...");
		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();

		log.info(Constants.Logs.START_LOG, Constants.Logs.CREATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID(), Constants.Logs.WORKFLOW_INSTANCE_ID, workflowInstanceId);

		IniResponseDTO res = null;
		IniEdsInvocationETY iniETY = iniInvocationSRV.findByWII(workflowInstanceId, ProcessorOperationEnum.PUBLISH, new Date());

		if(mongoPropsCfg.isEncryptionEnabled()) {
			List<String> fieldsToDecrypt = Arrays.asList("submissionSetEntry", "documentEntry", "tokenEntry");

			for (int i = 0; i < iniETY.getMetadata().size(); i++) {
				Document d = iniETY.getMetadata().get(i);

				for (String field : fieldsToDecrypt) {
					Object valueToDecrypt = d.get(field);

					if (valueToDecrypt != null) {
						// Se il campo è "tokenEntry", gestisci il caso speciale per "payload"
						if ("tokenEntry".equals(field)) {
							valueToDecrypt = ((Document) valueToDecrypt).get("payload");
						}

						Document decryptedDocument = mongoDbCfg.decryptAsDocument((Binary) valueToDecrypt);

						if ("tokenEntry".equals(field)) {
							d.put(field, new Document("payload", decryptedDocument));
						} else {
							d.put(field, decryptedDocument);
						}
					}
				}
			}			
		}

		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			String edsPublished = resolveEdsPublished(iniETY.getIssuer(), null);
			res = iniInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.PUBLISH, iniETY, edsPublished);
		} else {
			issuer = issuserSRV.findByIssuer(iniETY.getIssuer());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				String edsPublished = resolveEdsPublished(iniETY.getIssuer(), issuer);
				res = iniInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.PUBLISH, iniETY, edsPublished);
			} else {
				String edsPublished = resolveEdsPublished(iniETY.getIssuer(), issuer);
				res = iniMockInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.PUBLISH, edsPublished);
			}
		}

		log.info(Constants.Logs.END_LOG, Constants.Logs.CREATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID(),
				Constants.Logs.WORKFLOW_INSTANCE_ID, workflowInstanceId);

		boolean mockUar = isMockUar(iniETY.getIssuer(), issuer);

		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(),mockUar);
	}

	@Override
	public IniTraceResponseDTO delete(final DeleteRequestDTO requestBody, HttpServletRequest request) {
		log.debug("document id received: " + requestBody.getIdDoc() + ", calling ini delete client...");
		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();

		log.info(Constants.Logs.START_LOG, Constants.Logs.DELETE, Constants.Logs.TRACE_ID_LOG,
				traceInfoDTO.getTraceID(), "idDoc", requestBody.getIdDoc());

		IniResponseDTO res = null;
		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			res = iniInvocationSRV.deleteByDocumentId(requestBody);
		} else {
			issuer = issuserSRV.findByIssuer(requestBody.getIss());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				res = iniInvocationSRV.deleteByDocumentId(requestBody);
			} else {
				res = iniMockInvocationSRV.deleteByDocumentId(requestBody);
			}
		}

		log.info(Constants.Logs.END_LOG, Constants.Logs.DELETE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID(),
				"idDoc", requestBody.getIdDoc());

		boolean mockUar = isMockUar(requestBody.getIss(), issuer);
		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(),mockUar);
	}

	@Override
	public IniTraceResponseDTO update(final UpdateRequestDTO requestBody, HttpServletRequest request) {
		log.debug("Metadata received: {}, calling ini update client...", JsonUtility.objectToJson(requestBody));
		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();

		log.info(Constants.Logs.START_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());

		IniResponseDTO res = null;
		SubmitObjectsRequest req = JAXB.unmarshal(new StringReader(requestBody.getMarshallData()), SubmitObjectsRequest.class);
		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			res = iniInvocationSRV.updateByRequestBody(req, requestBody,false);
		} else {
			issuer = issuserSRV.findByIssuer(requestBody.getToken().getIss());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				res = iniInvocationSRV.updateByRequestBody(req, requestBody,false);
			} else {
				res = iniMockInvocationSRV.updateByRequestBody(req, requestBody);
			}
		}

		log.info(Constants.Logs.END_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());
		boolean mockUar = isMockUar(requestBody.getToken().getIss(), issuer);
		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(),mockUar);
	}

	@Override
	public IniTraceResponseDTO replace(final String workflowInstanceId, HttpServletRequest request) {
		log.debug("Workflow instance id received replace:" + workflowInstanceId + ", calling ini invocation client...");
		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();

		log.info(Constants.Logs.START_LOG, Constants.Logs.REPLACE,
				Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID(),
				Constants.Logs.WORKFLOW_INSTANCE_ID, workflowInstanceId);

		IniResponseDTO res = null;
		IniEdsInvocationETY iniETY = iniInvocationSRV.findByWII(workflowInstanceId, ProcessorOperationEnum.REPLACE,
				new Date());

		if(mongoPropsCfg.isEncryptionEnabled()) {
			List<String> fieldsToDecrypt = Arrays.asList("submissionSetEntry", "documentEntry", "tokenEntry");

			for (int i = 0; i < iniETY.getMetadata().size(); i++) {
				Document d = iniETY.getMetadata().get(i);

				for (String field : fieldsToDecrypt) {
					Object valueToDecrypt = d.get(field);

					if (valueToDecrypt != null) {
						// Se il campo è "tokenEntry", gestisci il caso speciale per "payload"
						if ("tokenEntry".equals(field)) {
							valueToDecrypt = ((Document) valueToDecrypt).get("payload");
						}

						Document decryptedDocument = mongoDbCfg.decryptAsDocument((Binary) valueToDecrypt);

						if ("tokenEntry".equals(field)) {
							d.put(field, new Document("payload", decryptedDocument));
						} else {
							d.put(field, decryptedDocument);
						}
					}
				}
			}			
		}

		IssuerETY issuer = null;
		// The new document copies the EDSpublished slot of the replaced one, as is:
		// if the replaced document had no slot, none is written (null).
		String edsPublished = extractEdsPublished(iniETY);
		if (!iniCFG.isMockEnable()) {
			res = iniInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.REPLACE, iniETY, edsPublished);
		} else {
			issuer = issuserSRV.findByIssuer(iniETY.getIssuer());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				res = iniInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.REPLACE, iniETY, edsPublished);
			} else {
				res = iniMockInvocationSRV.publishOrReplaceOnIni(workflowInstanceId, ProcessorOperationEnum.REPLACE, edsPublished);
			}
		}

		log.info(Constants.Logs.END_LOG, Constants.Logs.REPLACE,
				Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID(),
				Constants.Logs.WORKFLOW_INSTANCE_ID, workflowInstanceId);

		// mockEds must reflect the slot actually written: unless the document inherits
		// EDSpublished=TRUE from the replaced one, the indexer must not call EDS.
		boolean mockUar = !"TRUE".equals(edsPublished);

		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(),mockUar);
	}

	/**
	 * EDSpublished value to write for the new document (the replaced document's value),
	 * carried by the dispatcher inside the already decrypted document entry.
	 *
	 * @return {@code "TRUE"} or {@code "FALSE"} (case-insensitive, surrounding blanks ignored);
	 *         {@code null} if missing or not a valid value, in which case no slot is written
	 */
	private static String extractEdsPublished(final IniEdsInvocationETY iniETY) {
		DocumentTreeDTO tree = RequestUtility.extractDocumentsFromMetadata(iniETY.getMetadata());
		DocumentEntryDTO documentEntry = tree.getDocumentEntry() != null
				? CommonUtility.extractDocumentEntry(tree.getDocumentEntry()) : null;
		String value = documentEntry != null ? documentEntry.getEdsPublished() : null;
		if (value == null) {
			return null;
		}
		value = value.trim();
		if ("TRUE".equalsIgnoreCase(value)) {
			return "TRUE";
		}
		if ("FALSE".equalsIgnoreCase(value)) {
			return "FALSE";
		}
		return null;
	}

	@Override
	public ResponseEntity<GetMetadatiResponseDTO> getMetadati(String idDoc, GetMetadatiReqDTO req,HttpServletRequest request) {
		log.warn("Get metadati - Attenzione il token usato è configurabile dalle properties. Non usare in ambiente di produzione");
		JWTTokenDTO token = new JWTTokenDTO();
		token.setPayload(RequestUtility.buildPayloadFromReq(req));

		GetMetadatiResponseDTO out = new GetMetadatiResponseDTO();
		LogTraceInfoDTO traceInfo = getLogTraceInfo();
		out.setTraceID(traceInfo.getTraceID());
		out.setSpanID(traceInfo.getSpanID());

		if (!iniCFG.isMockEnable()) {
			out.setResponse(iniInvocationSRV.getMetadata(idDoc, token));
		} else {
			if (!issuserSRV.isMocked(req.getIss())) {
				out.setResponse(iniInvocationSRV.getMetadata(idDoc, token));
			} else {
				out.setResponse(iniMockInvocationSRV.getMetadata(idDoc, token));
			}

		}

		return new ResponseEntity<>(out, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<GetDocumentMetadataResponseDTO> getDocumentMetadata(String idDoc, GetReferenceReqDTO requestBody, HttpServletRequest request) {
		JWTTokenDTO token = new JWTTokenDTO();
		token.setPayload(requestBody.getToken());
		GetDocumentMetadataResponseDTO out;
		try {
			if (!iniCFG.isMockEnable()) {
				out = iniInvocationSRV.getDocumentMetadata(idDoc, token, requestBody.getWorkflowInstanceId());
			} else {
				boolean mocked = issuserSRV.isMocked(requestBody.getToken().getIss());
				if (!mocked) {
					out = iniInvocationSRV.getDocumentMetadata(idDoc, token, requestBody.getWorkflowInstanceId());
				} else {
					IssuerETY issuer = issuserSRV.findByIssuer(requestBody.getToken().getIss());
					out = iniMockInvocationSRV.getDocumentMetadata(idDoc, token, requestBody.getWorkflowInstanceId(),
							resolveEdsPublished(requestBody.getToken().getIss(), issuer));
				}
			}
		} catch (NotFoundException ex) {
			// Documento non trovato su INI: lasciata propagare al ControllerExceptionHandler (404), come per get-reference
			throw ex;
		} catch (Exception ex) {
			log.error("Error in getDocumentMetadata for idDoc {}", idDoc, ex);
			out = new GetDocumentMetadataResponseDTO();
			out.setErrorMessage(ex.getMessage());
		}
		return new ResponseEntity<>(out, HttpStatus.OK);
	}

	@Override
	public GetMergedMetadatiResponseDTO getMergedMetadati(final MergedMetadatiRequestDTO requestBody,HttpServletRequest request) {
		log.debug("Call merged metadati");
		GetMergedMetadatiDTO mergedMetadati = null;

		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			mergedMetadati = iniInvocationSRV.getMergedMetadati(requestBody.getIdDoc(), requestBody);
		} else {
			issuer = issuserSRV.findByIssuer(requestBody.getToken().getIss());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				mergedMetadati = iniInvocationSRV.getMergedMetadati(requestBody.getIdDoc(), requestBody);
			} else {
				mergedMetadati = iniMockInvocationSRV.getMergedMetadati(requestBody.getIdDoc(), requestBody,
						resolveEdsPublished(requestBody.getToken().getIss(), issuer));
			}
		}

		boolean mockUar = isMockUar(requestBody.getToken().getIss(), issuer);
		return new GetMergedMetadatiResponseDTO(getLogTraceInfo(), mergedMetadati.getErrorMessage(),
				mergedMetadati.getMarshallResponse(),
				mergedMetadati.getDocumentType(), mergedMetadati.getAuthorInstitution(),
				mergedMetadati.getAdministrativeRequest(),mockUar, mergedMetadati.getEdsPublished(),
				mergedMetadati.getClassCode());
	}

	@Override
	public ResponseEntity<GetMetadatiCrashProgramResponseDTO> getMetadatiPostCrash(String idDoc, GetMetadatiReqDTO jwtPayload,
			HttpServletRequest request) {
		JWTTokenDTO token = new JWTTokenDTO();
		token.setPayload(RequestUtility.buildPayloadFromReq(jwtPayload));

		boolean documentFound = true;
		AdhocQueryResponse res = iniInvocationSRV.getMetadata(idDoc, token);
		if (res.getRegistryErrorList() != null && !CollectionUtils.isEmpty(res.getRegistryErrorList().getRegistryError())) {
			for(RegistryError error : res.getRegistryErrorList().getRegistryError()) {
				if (error.getCodeContext().equals("No results from the query")) {
					documentFound = false;
					break;
				}
			}
		}
		GetMetadatiCrashProgramDTO metadati = null;
		if(documentFound) {
			metadati = buildFromAdhocQueryRes(res);
		}

		GetMetadatiCrashProgramResponseDTO out = new GetMetadatiCrashProgramResponseDTO();
		out.setMetadati(metadati);
		out.setFoundDocument(documentFound);
		return new ResponseEntity<>(out, HttpStatus.OK);
	}


	private GetMetadatiCrashProgramDTO buildFromAdhocQueryRes(AdhocQueryResponse response) {
		GetMetadatiCrashProgramDTO metadati = new GetMetadatiCrashProgramDTO();

		List<JAXBElement<? extends IdentifiableType>> identifiableList = new ArrayList<>(
				response.getRegistryObjectList().getIdentifiable());
		Optional<JAXBElement<? extends IdentifiableType>> optExtrinsicObject = identifiableList.stream()
				.filter(e -> e.getValue() instanceof ExtrinsicObjectType)
				.findFirst();
		if (optExtrinsicObject.isPresent()) {
			ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) optExtrinsicObject.get().getValue();
			for(SlotType1 slot : extrinsicObject.getSlot()){

				if("repositoryUniqueId".equals(slot.getName())){
					metadati.setSlotIdentificativoRep(slot.getValueList().getValue().get(0));
				}

				if("urn:ita:2022:administrativeRequest".equals(slot.getName())){
					metadati.setSlotAdministrativeRequest(slot.getValueList().getValue());
				}

				if("serviceStartTime".equals(slot.getName())){
					metadati.setSlotDataInizioPrestazione(slot.getValueList().getValue().get(0));
				}

				if("serviceStopTime".equals(slot.getName())){
					metadati.setSlotDataFinePrestazione(slot.getValueList().getValue().get(0));
				}

				if("urn:ita:2017:repository-type".equals(slot.getName())){
					metadati.setSlotConservazioneANorma(slot.getValueList().getValue().get(0));
				}

				if("urn:ita:2022:urn:ita:2022:description".equals(slot.getName())){
					metadati.setSlotDescriptions(slot.getValueList().getValue());
				}
			}
			for(ClassificationType classificationType : extrinsicObject.getClassification()){
				if("ClassCodeId_1".equals(classificationType.getId())){
					metadati.setClassificationTipoDocumentoLivAlto(classificationType.getNodeRepresentation());
				}

				if("healthcareFacilityTypeCode_1".equals(classificationType.getId())){
					metadati.setClassificationTipologiaStruttura(classificationType.getNodeRepresentation());
				}

				if("practiceSettingCode_1".equals(classificationType.getId())){
					metadati.setClassificationAssettoOrganizzativo(classificationType.getNodeRepresentation());
				}

				if("EventCodeList_1_1".equals(classificationType.getId())){
					metadati.setClassificationAttiCliniciRegoleAccesso(Arrays.asList(classificationType.getNodeRepresentation()));
				}

			}

		}

		return metadati;
	}


	@Override
	public IniAuditsDto getEventByWii(String workflowInstanceId, HttpServletRequest request) {
		return auditIniSrv.findByWii(workflowInstanceId);
	}
	
	@Override
	public IniTraceResponseDTO updateOscuramentoCatena(final UpdateOscuramentoRequestDTO requestBody, HttpServletRequest request) {
		log.debug("Metadata received: {}, calling ini update client...", JsonUtility.objectToJson(requestBody));
		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();

		log.info(Constants.Logs.START_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());

		IniResponseDTO res = null;
		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			res = iniInvocationSRV.updateOscuramentoByRequestBody(requestBody);
		} else {
			issuer = issuserSRV.findByIssuer(requestBody.getToken().getIss());
			boolean mocked = true;
			if (issuer != null) {
				mocked = issuer.getMock();
			}
			if (!mocked) {
				res = iniInvocationSRV.updateOscuramentoByRequestBody(requestBody);
			} else {
				res = iniMockInvocationSRV.updateOscuramentoByRequestBody(requestBody);
			}
		}

		log.info(Constants.Logs.END_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());
		boolean mockUar = isMockUar(requestBody.getToken().getIss(), issuer);
		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(),mockUar);
	}

	@Override
	public IniTraceResponseDTO updateEdsPublished(final String idDoc, final UpdateEdsPublishedRequestDTO requestBody, HttpServletRequest request) {
		if (StringUtility.isNullOrEmpty(idDoc)) {
			throw new InputValidationException("Il campo idDoc deve essere valorizzato");
		}
		if (requestBody == null || requestBody.getToken() == null) {
			throw new InputValidationException("Il campo token deve essere valorizzato");
		}
		if (!"TRUE".equals(requestBody.getEdsPublished()) && !"FALSE".equals(requestBody.getEdsPublished())) {
			throw new InputValidationException("Il campo edsPublished deve valere TRUE o FALSE");
		}

		final LogTraceInfoDTO traceInfoDTO = getLogTraceInfo();
		log.info(Constants.Logs.START_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());

		IniResponseDTO res;
		IssuerETY issuer = null;
		if (!iniCFG.isMockEnable()) {
			res = iniInvocationSRV.updateEdsPublished(idDoc, requestBody);
		} else {
			issuer = issuserSRV.findByIssuer(requestBody.getToken().getIss());
			boolean mocked = issuer == null || Boolean.TRUE.equals(issuer.getMock());
			res = mocked ? iniMockInvocationSRV.updateEdsPublished(idDoc, requestBody)
					: iniInvocationSRV.updateEdsPublished(idDoc, requestBody);
		}

		log.info(Constants.Logs.END_UPDATE_LOG, Constants.Logs.UPDATE, Constants.Logs.TRACE_ID_LOG, traceInfoDTO.getTraceID());
		boolean mockUar = isMockUar(requestBody.getToken().getIss(), issuer);
		return new IniTraceResponseDTO(getLogTraceInfo(), res.getEsito(), res.getMessage(), mockUar);
	}

}
