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
package it.finanze.sanita.fse2.ms.iniclient.service.impl;

import static it.finanze.sanita.fse2.ms.iniclient.config.Constants.IniClientConstants.SEVERITY_CODE_CONTEXT;
import static it.finanze.sanita.fse2.ms.iniclient.config.Constants.IniClientConstants.SEVERITY_CODE_HEAD_ERROR_MESSAGE;
import static it.finanze.sanita.fse2.ms.iniclient.config.Constants.IniClientConstants.SEVERITY_HEAD_ERROR_MESSAGE;

import java.io.StringWriter;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.bind.JAXB;
import javax.xml.bind.JAXBElement;
import javax.xml.ws.soap.SOAPFaultException;

import com.sun.xml.ws.client.ClientTransportException;

import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetDocumentMetadataResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import it.finanze.sanita.fse2.ms.iniclient.client.IIniClient;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldException;
import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import it.finanze.sanita.fse2.ms.iniclient.dto.DeleteRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentEntryDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.DocumentTreeDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.GetMergedMetadatiDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.IniResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTPayloadDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.JWTTokenDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.MergedMetadatiRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.SubmissionSetEntryDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateEdsPublishedRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateOscuramentoRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.UpdateRequestDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetReferenceResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.enums.ActionEnumType;
import it.finanze.sanita.fse2.ms.iniclient.enums.ProcessorOperationEnum;
import it.finanze.sanita.fse2.ms.iniclient.enums.SearchTypeEnum;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.DocumentReferenceNotFoundException;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.IdDocumentNotFoundException;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.MergeMetadatoNotFoundException;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.base.BusinessException;
import it.finanze.sanita.fse2.ms.iniclient.exceptions.base.NotFoundException;
import it.finanze.sanita.fse2.ms.iniclient.logging.LoggerHelper;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.IniEdsInvocationETY;
import it.finanze.sanita.fse2.ms.iniclient.repository.mongo.impl.IniInvocationRepo;
import it.finanze.sanita.fse2.ms.iniclient.service.IConfigSRV;
import it.finanze.sanita.fse2.ms.iniclient.service.IIniInvocationSRV;
import it.finanze.sanita.fse2.ms.iniclient.utility.RequestUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.StringUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.CommonUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.SamlHeaderBuilderUtility;
import it.finanze.sanita.fse2.ms.iniclient.utility.update.UpdateBodyBuilderUtility;
import lombok.extern.slf4j.Slf4j;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.query._3.AdhocQueryResponse;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ClassificationType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExtrinsicObjectType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.IdentifiableType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.InternationalStringType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.SlotType1;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryError;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryResponseType;

@Service
@Slf4j
public class IniInvocationSRV implements IIniInvocationSRV {

	private static final String WARNING = "urn:oasis:names:tc:ebxml-regrep:ErrorSeverityType:Warning";
	private static final String WARNING_SEVERITY_SUFFIX = ":Warning";
	private static final String R220_CODE = "R220";

	/**
	 * Marker of an update that could not reach INI because of a network error; recognised by the indexer as transient.
	 */
	public static final String TRANSPORT_ERROR_PREFIX = "TRANSPORT_ERROR";

	/**
	 * Network errors towards INI (searched in the whole cause chain) that make an update worth retrying.
	 */
	private static final List<Class<? extends Throwable>> TRANSPORT_EXCEPTIONS = List.of(
			ConnectException.class, NoRouteToHostException.class, UnknownHostException.class,
			SocketTimeoutException.class, SocketException.class, ClientTransportException.class);

	@Autowired
	private IniInvocationRepo iniInvocationRepo;

	@Autowired
	private IConfigSRV configSRV;

	@Autowired
	private IIniClient iniClient;

	@Autowired
	private LoggerHelper logger;
	
	@Autowired
	private SamlHeaderBuilderUtility samlHeaderBuilderUtility;


	@Override
	public IniResponseDTO publishOrReplaceOnIni(final String workflowInstanceId, final ProcessorOperationEnum operation, IniEdsInvocationETY iniInvocationETY, String edsPublished) {
		final Date startingDate = new Date();

		IniResponseDTO out = null;
		if(ProcessorOperationEnum.PUBLISH.equals(operation)) {
			out = publishByWorkflowInstanceId(iniInvocationETY, startingDate, workflowInstanceId, edsPublished);
		} else if(ProcessorOperationEnum.REPLACE.equals(operation)) {
			out = replaceByWorkflowInstanceId(iniInvocationETY, startingDate, workflowInstanceId, edsPublished);
		}

		return out;
	}

	public IniEdsInvocationETY findByWII(final String workflowInstanceId, final ProcessorOperationEnum operation, final Date startingDate) {
		IniEdsInvocationETY iniInvocationETY = iniInvocationRepo.findByWorkflowInstanceId(workflowInstanceId);
		if(iniInvocationETY==null) {
			String message = String.format("Record con wii %s per l'operazione di %s non trovato", workflowInstanceId, operation);
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL, workflowInstanceId,message, operation.getOperation(), startingDate, operation.getErrorType(), 
					null,null, new JWTPayloadDTO(),null,null);
			throw new IdDocumentNotFoundException(message);
		}
		return iniInvocationETY;
	}

	private IniResponseDTO publishByWorkflowInstanceId(final IniEdsInvocationETY iniInvocationETY, final Date startingDate, final String workflowInstanceId,
			String edsPublished) {
		DocumentTreeDTO documentTreeDTO = RequestUtility.extractDocumentsFromMetadata(iniInvocationETY.getMetadata());

		String documentType = CommonUtility.extractDocumentType(documentTreeDTO);
		String fiscalCode = CommonUtility.extractFiscalCodeFromDocumentTree(documentTreeDTO);
		
		JWTTokenDTO jwtTokenDTO = samlHeaderBuilderUtility.extractTokenEntry(documentTreeDTO.getTokenEntry());
		JWTPayloadDTO tokenPayloadDTO = jwtTokenDTO.getPayload();
		
		IniResponseDTO out = new IniResponseDTO();
		DocumentEntryDTO documentEntryDTO = CommonUtility.extractDocumentEntry(documentTreeDTO.getDocumentEntry());
		final String idDoc = documentEntryDTO != null ? documentEntryDTO.getUniqueId() : null;
		SubmissionSetEntryDTO submissionSetEntryDTO = CommonUtility.extractSubmissionSetEntry(documentTreeDTO.getSubmissionSetEntry());
		
		try {
			RegistryResponseType res = iniClient.sendPublicationData(documentEntryDTO, submissionSetEntryDTO, jwtTokenDTO,
					workflowInstanceId,startingDate,edsPublished);

			if (res.getRegistryErrorList() != null && !CollectionUtils.isEmpty(res.getRegistryErrorList().getRegistryError())) {
				StringBuilder msg = new StringBuilder();
				for(RegistryError error : res.getRegistryErrorList().getRegistryError()) {
					msg.
					append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity()).
					append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode()).
					append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
					
					if (!WARNING.equals(error.getSeverity())) {
						out.setEsito(false);
					} 
				}

				if(!StringUtility.isNullOrEmpty(msg.toString())) {
					out.setMessage(msg.toString());
				}
			} 

			String message = "Operazione eseguita su INI";
			if(Boolean.FALSE.equals(out.getEsito())) {
				message += ": " + out.getMessage();
				logger.error(Constants.AppConstants.LOG_TYPE_CONTROL, iniInvocationETY.getWorkflowInstanceId(), message, ProcessorOperationEnum.PUBLISH.getOperation(), startingDate, ProcessorOperationEnum.PUBLISH.getErrorType(), documentType, fiscalCode, tokenPayloadDTO, null, null, idDoc);
			} else {
				logger.info(Constants.AppConstants.LOG_TYPE_CONTROL,iniInvocationETY.getWorkflowInstanceId(), message, ProcessorOperationEnum.PUBLISH.getOperation(), startingDate, documentType, fiscalCode, tokenPayloadDTO, null, null, idDoc);
				logger.info(Constants.AppConstants.LOG_TYPE_KPI,null, message, ProcessorOperationEnum.PUBLISH.getOperation(), startingDate, documentType, fiscalCode, tokenPayloadDTO,  documentEntryDTO.getAdministrativeRequest(), documentEntryDTO.getAuthorInstitution());
			}
		} catch(Exception ex) {
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL,iniInvocationETY.getWorkflowInstanceId(), "Errore riscontrato durante l'esecuzione dell'operazione su INI:" + out.getMessage(), ProcessorOperationEnum.PUBLISH.getOperation(), startingDate, ProcessorOperationEnum.PUBLISH.getErrorType(), documentType, fiscalCode, tokenPayloadDTO, null, null, idDoc);
			throw new BusinessException(ex);
		}

		return out;
	}

	private IniResponseDTO replaceByWorkflowInstanceId(final IniEdsInvocationETY iniInvocationETY, final Date startingDate, final String workflowInstanceId,
			String edsPublished) {
		IniResponseDTO out = new IniResponseDTO();
		DocumentTreeDTO documentTreeDTO = RequestUtility.extractDocumentsFromMetadata(iniInvocationETY.getMetadata());

		String documentType = CommonUtility.extractDocumentType(documentTreeDTO);
		String fiscalCode = CommonUtility.extractFiscalCodeFromDocumentTree(documentTreeDTO);

		JWTTokenDTO jwtTokenDTO = samlHeaderBuilderUtility.extractTokenEntry(documentTreeDTO.getTokenEntry());
		JWTPayloadDTO tokenPayloadDTO = jwtTokenDTO.getPayload();
		DocumentEntryDTO documentEntryDTO = CommonUtility.extractDocumentEntry(documentTreeDTO.getDocumentEntry());
		final String idDoc = documentEntryDTO != null ? documentEntryDTO.getUniqueId() : null;
		SubmissionSetEntryDTO submissionSetEntryDTO = CommonUtility.extractSubmissionSetEntry(documentTreeDTO.getSubmissionSetEntry());
		
		try {
			RegistryResponseType res = iniClient.sendReplaceData(documentEntryDTO, submissionSetEntryDTO, jwtTokenDTO, iniInvocationETY.getRiferimentoIni(),
					workflowInstanceId,startingDate,edsPublished);

			if (res.getRegistryErrorList() != null && !CollectionUtils.isEmpty(res.getRegistryErrorList().getRegistryError())) {
				StringBuilder msg = new StringBuilder();
				for(RegistryError error : res.getRegistryErrorList().getRegistryError()) {
					msg.
					append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity()).
					append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode()).
					append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
					if (!WARNING.equals(error.getSeverity())) {
						out.setEsito(false);
					} 
				}
				
				if(!StringUtility.isNullOrEmpty(msg.toString())) {
					out.setMessage(msg.toString());
				}
			}

			String message = "Operazione eseguita su INI";
			if(Boolean.FALSE.equals(out.getEsito())) {
				message += ": " + out.getMessage();
				logger.error(Constants.AppConstants.LOG_TYPE_CONTROL, iniInvocationETY.getWorkflowInstanceId(),message, ProcessorOperationEnum.REPLACE.getOperation(), startingDate, ProcessorOperationEnum.REPLACE.getErrorType(), documentType, fiscalCode,tokenPayloadDTO, null, null, idDoc);
			} else {
				logger.info(Constants.AppConstants.LOG_TYPE_CONTROL, iniInvocationETY.getWorkflowInstanceId(),message, ProcessorOperationEnum.REPLACE.getOperation(), startingDate, documentType, fiscalCode, tokenPayloadDTO, null, null, idDoc);
				logger.info(Constants.AppConstants.LOG_TYPE_KPI, null,message, ProcessorOperationEnum.REPLACE.getOperation(), startingDate, documentType, fiscalCode, tokenPayloadDTO, documentEntryDTO.getAdministrativeRequest(), documentEntryDTO.getAuthorInstitution());
			}
		} catch(Exception ex) {
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL,iniInvocationETY.getWorkflowInstanceId(),"Errore riscontrato durante l'esecuzione dell'operazione su INI:" + out.getMessage(), 
					ProcessorOperationEnum.REPLACE.getOperation(), startingDate, ProcessorOperationEnum.REPLACE.getErrorType(), documentType,fiscalCode, tokenPayloadDTO, null, null, idDoc);
			throw new BusinessException(ex);
		}
		return out;
	}
	 
	
	@Override
	public IniResponseDTO deleteByDocumentId(final DeleteRequestDTO deleteRequestDTO) {
		final Date startingDate = new Date();
		IniResponseDTO out = new IniResponseDTO();
		
		String fiscalCode = CommonUtility.extractFiscalCodeFromJwtSub(deleteRequestDTO.getSub());
		JWTPayloadDTO jwtPayloadDTO = CommonUtility.buildJwtPayloadFromDeleteRequest(deleteRequestDTO);
		
		try {
			
			StringBuilder errorMsg = new StringBuilder();
			RegistryResponseType res = iniClient.sendDeleteData(deleteRequestDTO,jwtPayloadDTO,deleteRequestDTO.getUuid(),startingDate);

			if (res.getRegistryErrorList() != null && !CollectionUtils.isEmpty(res.getRegistryErrorList().getRegistryError())) {
				for(RegistryError error : res.getRegistryErrorList().getRegistryError()) {
					errorMsg.
						append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity()).
						append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode()).
						append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
				}
				
				if(!StringUtility.isNullOrEmpty(errorMsg.toString())) {
					out.setMessage(errorMsg.toString());
					out.setEsito(false);
				}
			}

			if(!StringUtility.isNullOrEmpty(errorMsg.toString())) {
				out.setEsito(false);						
				out.setMessage(errorMsg.toString());
			}
			
			String message = "Operazione eseguita su INI";
			if(Boolean.FALSE.equals(out.getEsito())) {
				message += ": " + out.getMessage();
				logger.error(Constants.AppConstants.LOG_TYPE_CONTROL, deleteRequestDTO.getWorkflow_instance_id(),message, ProcessorOperationEnum.DELETE.getOperation(), startingDate, ProcessorOperationEnum.DELETE.getErrorType(), deleteRequestDTO.getDocumentType(), fiscalCode, jwtPayloadDTO, null, null, deleteRequestDTO.getIdDoc());
			} else {
				logger.info(Constants.AppConstants.LOG_TYPE_CONTROL, deleteRequestDTO.getWorkflow_instance_id() ,message, ProcessorOperationEnum.DELETE.getOperation(), startingDate, deleteRequestDTO.getDocumentType(),  fiscalCode, jwtPayloadDTO, null, null, deleteRequestDTO.getIdDoc());
				logger.info(Constants.AppConstants.LOG_TYPE_KPI, null,message, ProcessorOperationEnum.DELETE.getOperation(), startingDate, deleteRequestDTO.getDocumentType(), fiscalCode, jwtPayloadDTO, deleteRequestDTO.getAdministrative_request(), deleteRequestDTO.getAuthor_institution());
			}
		} catch (Exception ex) {
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL,deleteRequestDTO.getWorkflow_instance_id(), "Errore riscontrato durante l'esecuzione dell'operazione su INI:" + out.getMessage(), 
					ProcessorOperationEnum.DELETE.getOperation(), startingDate, ProcessorOperationEnum.DELETE.getErrorType(), deleteRequestDTO.getDocumentType(),fiscalCode, jwtPayloadDTO, null, null, deleteRequestDTO.getIdDoc());
			throw new BusinessException(ex);
		}
		return out;
	}
 
	@Override
	public IniResponseDTO updateByRequestBody(SubmitObjectsRequest submitObjectRequest, final UpdateRequestDTO updateRequestDTO,
			final boolean callUpdateV2) {
		final Date startingDate = new Date();
		IniResponseDTO out = new IniResponseDTO();
		JWTTokenDTO token = new JWTTokenDTO(updateRequestDTO.getToken());
		JWTPayloadDTO payloadToken = token.getPayload();
		
		String fiscalCode = CommonUtility.extractFiscalCodeFromJwtSub(token.getPayload().getSub());
		final String idDoc = CommonUtility.extractUniqueIdFromSubmitObjectsRequest(submitObjectRequest);
		
		try {
			StringBuilder errorMsg = new StringBuilder();
			RegistryResponseType registryResponse = null;
			if(callUpdateV2) {
				registryResponse = iniClient.sendUpdateV2Data(submitObjectRequest,token,updateRequestDTO.getWorkflow_instance_id(),startingDate);
			} else {
				registryResponse = iniClient.sendUpdateData(submitObjectRequest,token,updateRequestDTO.getWorkflow_instance_id(),startingDate);
			}
			 
			if (registryResponse.getRegistryErrorList() != null && !CollectionUtils.isEmpty(registryResponse.getRegistryErrorList().getRegistryError())) {
				for(RegistryError error : registryResponse.getRegistryErrorList().getRegistryError()) {
					if (!WARNING.equals(error.getSeverity())) {
						errorMsg.
							append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity()).
							append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode()).
							append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
					}
				}
			}

			if(!StringUtility.isNullOrEmpty(errorMsg.toString())) {
				// INI rejected the update: answer esito=false (HTTP 200) so that the dispatcher can hand it over
				// to the async retry, as for delete/publish/replace. The indexer decides whether to retry it.
				out.setEsito(false);
				out.setMessage(errorMsg.toString());
				logger.error(Constants.AppConstants.LOG_TYPE_CONTROL,updateRequestDTO.getWorkflow_instance_id(), errorMsg.toString(), ProcessorOperationEnum.UPDATE.getOperation(), startingDate, ProcessorOperationEnum.UPDATE.getErrorType(), updateRequestDTO.getDocumentType(), fiscalCode, payloadToken, updateRequestDTO.getAdministrative_request(), updateRequestDTO.getAuthor_institution(), idDoc);
			}
		} catch(Exception ex) {
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL,updateRequestDTO.getWorkflow_instance_id(), "Errore riscontrato durante l'esecuzione dell'operazione su INI:" + out.getMessage(), ProcessorOperationEnum.UPDATE.getOperation(), startingDate, ProcessorOperationEnum.UPDATE.getErrorType(), updateRequestDTO.getDocumentType(),fiscalCode, payloadToken, null, null, idDoc);
			final Throwable transportCause = findTransportCause(ex);
			if (transportCause != null) {
				// INI not reachable (network error): answer esito=false (HTTP 200) with the TRANSPORT_ERROR marker,
				// which the indexer treats as transient like CRF1, so that the update goes to the async retry
				IniResponseDTO transportOut = new IniResponseDTO();
				transportOut.setEsito(false);
				transportOut.setMessage(TRANSPORT_ERROR_PREFIX + ": " + transportCause.getClass().getSimpleName());
				return transportOut;
			}
			throw new BusinessException(ex);
		}

		if (Boolean.TRUE.equals(out.getEsito())) {
			String message = "Operazione eseguita su INI";
			logger.info(Constants.AppConstants.LOG_TYPE_CONTROL,updateRequestDTO.getWorkflow_instance_id(), message, ProcessorOperationEnum.UPDATE.getOperation(), startingDate, updateRequestDTO.getDocumentType(), fiscalCode,payloadToken, null, null, idDoc);
			logger.info(Constants.AppConstants.LOG_TYPE_KPI,null, message, ProcessorOperationEnum.UPDATE.getOperation(), startingDate, updateRequestDTO.getDocumentType(), fiscalCode,payloadToken, updateRequestDTO.getAdministrative_request(), updateRequestDTO.getAuthor_institution());
		}

		return out;
	}

	/**
	 * Returns the network error that prevented the update from reaching INI, or null if the failure is of another
	 * kind. SOAP faults and Shield rejections are answers about the request, not network errors, even when JAX-WS
	 * wraps them in a WebServiceException: they stay permanent.
	 */
	static Throwable findTransportCause(final Throwable ex) {
		for (Throwable cause = ex; cause != null; cause = cause.getCause() == cause ? null : cause.getCause()) {
			if (cause instanceof ShieldException || cause instanceof SOAPFaultException) {
				return null;
			}
		}
		for (Throwable cause = ex; cause != null; cause = cause.getCause() == cause ? null : cause.getCause()) {
			for (Class<? extends Throwable> type : TRANSPORT_EXCEPTIONS) {
				if (type.isInstance(cause)) {
					return cause;
				}
			}
		}
		return null;
	}


	@Override
	public GetDocumentMetadataResponseDTO getDocumentMetadata(final String oid, final JWTTokenDTO tokenDTO, final String workflowInstanceId) {
		final Date startingDate = new Date();
		JWTTokenDTO reconfiguredToken = RequestUtility.configureReadTokenPerAction(tokenDTO, ActionEnumType.READ_METADATA);
		AdhocQueryResponse response = iniClient.getReferenceMetadata(oid, SearchTypeEnum.LEAF_CLASS.getSearchKey(),
				reconfiguredToken, ActionEnumType.READ_METADATA, workflowInstanceId, startingDate);

		if (response == null
				|| response.getRegistryObjectList() == null
				|| response.getRegistryObjectList().getIdentifiable().isEmpty()) {
			throw new MergeMetadatoNotFoundException("Metadati non trovati per documento: " + oid);
		}

		// Extract typed fields using existing CommonUtility helpers
		GetDocumentMetadataResponseDTO out = new GetDocumentMetadataResponseDTO();

		List<JAXBElement<? extends IdentifiableType>> elements = response.getRegistryObjectList().getIdentifiable();
		out.setUuid(extractDocumentEntryUuid(elements, oid));
		out.setDocumentType(CommonUtility.extractDocumentTypeFromQueryResponse(response));
		out.setAuthorInstitution(CommonUtility.extractAuthorInstitutionFromQueryResponse(response));
		out.setAdministrativeRequest(CommonUtility.extractAdministrativeRequestFromQueryResponse(response));
		out.setEdsPublished(CommonUtility.extractEdsPublishedSlotValue(response));
		out.setMetadata(CommonUtility.extractSlotMetadataMap(response));

		return out;
	}

	/**
	 * Estrae l'entryUUID del DocumentEntry dal RegistryObjectList di una ITI-18 LeafClass.
	 * <p>In ebXML RegRep / IHE XDS, {@code ExtrinsicObject/@id} e' l'entryUUID assegnato
	 * dal registry: e' il valore da usare come {@code targetObject} nelle associazioni RPLC
	 * (REPLACE ITI-42) e nelle richieste DeleteDocumentSet (DELETE).
	 */
	private String extractDocumentEntryUuid(final List<JAXBElement<? extends IdentifiableType>> elements, final String oid) {
		for (JAXBElement<? extends IdentifiableType> element : elements) {
			IdentifiableType value = element.getValue();
			if (value instanceof ExtrinsicObjectType) {
				ExtrinsicObjectType extrinsicObject = (ExtrinsicObjectType) value;
				String uuid = extrinsicObject.getId();
				if (!StringUtility.isNullOrEmpty(uuid)) {
					return uuid;
				}
			}
		}
		throw new MergeMetadatoNotFoundException("ExtrinsicObject non trovato nella response LeafClass per documento: " + oid);
	}

	@Override
	public AdhocQueryResponse getMetadata(String oid, JWTTokenDTO tokenDTO) {
		return iniClient.getReferenceUUID(oid, SearchTypeEnum.LEAF_CLASS.getSearchKey() ,tokenDTO);
	}

	@Override
	public GetReferenceResponseDTO getReference(final String oid, final JWTTokenDTO tokenDTO,String workflowInstanceId) {
		final Date startingDate = new Date();
		GetReferenceResponseDTO out = new GetReferenceResponseDTO();

		JWTTokenDTO reconfiguredToken = RequestUtility.configureReadTokenPerAction(tokenDTO, ActionEnumType.READ_REFERENCE);

		AdhocQueryResponse response = iniClient.getReferenceMetadata(oid, SearchTypeEnum.OBJECT_REF.getSearchKey(), reconfiguredToken, ActionEnumType.READ_REFERENCE,
				workflowInstanceId,startingDate);
		StringBuilder sb = buildReferenceResponse(response);

		if(response!=null && response.getTotalResultCount()!=null && response.getTotalResultCount().intValue()==0) {
			out.setErrorMessage("No record found");
			return out;
		}
		
		if(!StringUtility.isNullOrEmpty(sb.toString())){
			out.setErrorMessage(sb.toString());
		} else {
			String documentType = CommonUtility.extractDocumentTypeFromQueryResponse(response); 
			String authorInstitution = CommonUtility.extractAuthorInstitutionFromQueryResponse(response);

			List<String> administrativeRequest = CommonUtility.extractAdministrativeRequestFromQueryResponse(response);
			List<String> uuids = new ArrayList<>();
			List<JAXBElement<? extends IdentifiableType>> elements = response.getRegistryObjectList().getIdentifiable();
			for(int i=0; i<elements.size(); i++){
				String uuid = elements.get(i).getValue().getId();
				uuids.add(uuid);
			}
			out.setUuid(uuids);
			out.setDocumentType(documentType);
			out.setAuthorInstitution(authorInstitution);
			out.setAdministrativeRequest(administrativeRequest);
		}

		return out;
	}

	private static StringBuilder buildReferenceResponse(AdhocQueryResponse response) {
		StringBuilder sb = new StringBuilder();
		if (response.getRegistryErrorList() != null && !CollectionUtils.isEmpty(response.getRegistryErrorList().getRegistryError())) {
			for(RegistryError error : response.getRegistryErrorList().getRegistryError()) {
				if (error.getCodeContext().equals("No results from the query")) {
                    throw new DocumentReferenceNotFoundException();
				} else {
					sb.append(error.getCodeContext());
				}
			}
		}
		return sb;
	}


	@Override
	public GetMergedMetadatiDTO getMergedMetadati(final String oidToUpdate,final MergedMetadatiRequestDTO newMetadataDTO) {
		GetMergedMetadatiDTO out = new GetMergedMetadatiDTO();
		JWTTokenDTO token = new JWTTokenDTO(newMetadataDTO.getToken());

		JWTTokenDTO reconfiguredToken = RequestUtility.configureReadTokenPerAction(new JWTTokenDTO(newMetadataDTO.getToken()), ActionEnumType.READ_REFERENCE);
		AdhocQueryResponse oldMetadata = iniClient.getReferenceMetadata(oidToUpdate,SearchTypeEnum.LEAF_CLASS.getSearchKey(), reconfiguredToken,newMetadataDTO.getWorkflow_instance_id());
		
		out.setAuthorInstitution(CommonUtility.extractAuthorInstitutionFromQueryResponse(oldMetadata));
		out.setDocumentType(CommonUtility.extractDocumentTypeFromQueryResponse(oldMetadata));
		out.setEdsPublished(CommonUtility.extractEdsPublishedSlotValue(oldMetadata));
		out.setResourceHl7Type(CommonUtility.extractResourceHl7TypeFromQueryResponse(oldMetadata));
		out.setClassCode(CommonUtility.extractClassCodeFromQueryResponse(oldMetadata));

		if(oldMetadata.getRegistryObjectList().getIdentifiable().isEmpty()) {
			throw new MergeMetadatoNotFoundException("Attenzione, metadati non trovati");
		}		
		
		ExtrinsicObjectType val = (ExtrinsicObjectType)oldMetadata.getRegistryObjectList().getIdentifiable().get(0).getValue();
		String uuid = val.getId();
		if(!StringUtility.isNullOrEmpty(val.getLid())){
			uuid = val.getLid();
		}
		out.setLid(uuid);
		try (StringWriter sw = new StringWriter()) {
			SubmitObjectsRequest req = UpdateBodyBuilderUtility.buildSubmitObjectRequest(oldMetadata.getRegistryObjectList(),newMetadataDTO, uuid,token,oidToUpdate);
			JAXB.marshal(req, sw);
			out.setMarshallResponse(sw.toString());
		} catch(Exception ex) {
			log.error("Error while merge metadati", ex);
			throw new BusinessException(ex);
		} 
		return out;
	}

	@Override
	public IniResponseDTO updateOscuramentoByRequestBody(UpdateOscuramentoRequestDTO updateRequestDTO) {
		final Date startingDate = new Date();
		IniResponseDTO out = new IniResponseDTO();
		JWTTokenDTO token = new JWTTokenDTO(updateRequestDTO.getToken());
		if (!StringUtility.isNullOrEmpty(updateRequestDTO.getResourceHl7Type())) {
			token.getPayload().setResource_hl7_type(updateRequestDTO.getResourceHl7Type());
		}
		RequestUtility.enrichGatewayAttributes(token.getPayload());
		
		try {
			StringBuilder errorMsg = new StringBuilder();
			DocumentEntryDTO entry = new DocumentEntryDTO();
			entry.setEventCodeList(updateRequestDTO.getAttiCliniciRegoleAccesso());
			entry.setClassCode(updateRequestDTO.getClassCode());
			RegistryResponseType registryResponse = iniClient.sendOscuramentoData(entry,null, token,updateRequestDTO.getWorkflowInstanceId(),startingDate, updateRequestDTO.getLid(),
					updateRequestDTO.getUniqueId());
			String r220Warning = null;
			if (registryResponse.getRegistryErrorList() != null && !CollectionUtils.isEmpty(registryResponse.getRegistryErrorList().getRegistryError())) {
				for (RegistryError error : registryResponse.getRegistryErrorList().getRegistryError()) {
					boolean isWarning = error.getSeverity() != null && error.getSeverity().endsWith(WARNING_SEVERITY_SUFFIX);
					boolean isR220 = (error.getErrorCode() != null && error.getErrorCode().contains(R220_CODE))
							|| (error.getCodeContext() != null && error.getCodeContext().contains(R220_CODE));
					if (isWarning && isR220) {
						r220Warning = error.getCodeContext();

					} else if (!isWarning) {
						errorMsg.
							append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity()).
							append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode()).
							append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
					}
				}
			}

			if (!StringUtility.isNullOrEmpty(errorMsg.toString())) {
				out.setEsito(false);
				out.setMessage(errorMsg.toString());
				throw new BusinessException(errorMsg.toString());
			} 

			if (r220Warning == null) {
				throw new BusinessException("Risposta INI non valida: warning obbligatorio 'R220 - The requestor is RDA for the patient' assente");
			} else{
				out.setEsito(true);
				out.setMessage(R220_CODE + " - " + r220Warning);
			}
		} catch(Exception ex) {
			throw new BusinessException(ex);
		}

		return out;
	}

	@Override
	public IniResponseDTO updateEdsPublished(final String idDoc, final UpdateEdsPublishedRequestDTO requestDTO) {
		final Date startingDate = new Date();
		final String wii = requestDTO.getWorkflowInstanceId();
		IniResponseDTO out = new IniResponseDTO();
		JWTTokenDTO token = new JWTTokenDTO(requestDTO.getToken());
		String fiscalCode = CommonUtility.extractFiscalCodeFromJwtSub(token.getPayload().getSub());

		try {
			// 1. ITI-18 LeafClass: current metadata of the document
			JWTTokenDTO readToken = RequestUtility.configureReadTokenPerAction(token, ActionEnumType.READ_REFERENCE);
			AdhocQueryResponse oldMetadata = iniClient.getReferenceMetadata(idDoc, SearchTypeEnum.LEAF_CLASS.getSearchKey(), readToken, wii);
			if (oldMetadata.getRegistryObjectList() == null || oldMetadata.getRegistryObjectList().getIdentifiable().isEmpty()) {
				throw new MergeMetadatoNotFoundException("Metadati non trovati per documento: " + idDoc);
			}
			JAXBElement<? extends IdentifiableType> approved = UpdateBodyBuilderUtility.findApprovedExtrinsic(oldMetadata.getRegistryObjectList().getIdentifiable());
			if (approved == null) {
				throw new MergeMetadatoNotFoundException("ExtrinsicObject Approved non trovato per documento: " + idDoc);
			}
			ExtrinsicObjectType extrinsic = (ExtrinsicObjectType) approved.getValue();
			String lid = StringUtility.isNullOrEmpty(extrinsic.getLid()) ? extrinsic.getId() : extrinsic.getLid();

			// 2. Same metadata, only EDSpublished changes
			JWTTokenDTO updateToken = RequestUtility.configureReadTokenPerAction(token, ActionEnumType.UPDATE_V2);
			SubmitObjectsRequest request = UpdateBodyBuilderUtility.buildSubmitObjectRequestEdsPublished(
					oldMetadata.getRegistryObjectList(), requestDTO.getEdsPublished(), lid, updateToken);

			// 3. ITI-57
			RegistryResponseType registryResponse = iniClient.sendUpdateV2Data(request, updateToken, wii, startingDate);
			StringBuilder errorMsg = new StringBuilder();
			if (registryResponse.getRegistryErrorList() != null && !CollectionUtils.isEmpty(registryResponse.getRegistryErrorList().getRegistryError())) {
				for (RegistryError error : registryResponse.getRegistryErrorList().getRegistryError()) {
					if (!WARNING.equals(error.getSeverity())) {
						errorMsg.append(SEVERITY_HEAD_ERROR_MESSAGE).append(error.getSeverity())
								.append(SEVERITY_CODE_HEAD_ERROR_MESSAGE).append(error.getErrorCode())
								.append(SEVERITY_CODE_CONTEXT).append(error.getCodeContext());
					}
				}
			}
			if (!StringUtility.isNullOrEmpty(errorMsg.toString())) {
				out.setEsito(false);
				out.setMessage(errorMsg.toString());
			}
		} catch (Exception ex) {
			// Not blocking for the caller: the error is returned as esito=false (e.g. warning of the pregresso)
			log.error("Error while updating EDSpublished on INI for document {}", idDoc, ex);
			final Throwable networkCause = findEdsPublishedNetworkCause(ex);
			out.setEsito(false);
			out.setMessage(networkCause != null
					? EDS_PUBLISHED_TRANSPORT_ERROR + ": " + networkCause.getClass().getSimpleName()
					: rootCauseMessage(ex));
		}

		String message = Boolean.TRUE.equals(out.getEsito())
				? "Aggiornamento EDSpublished eseguito su INI"
				: "Aggiornamento EDSpublished non riuscito su INI: " + out.getMessage();
		if (Boolean.TRUE.equals(out.getEsito())) {
			logger.info(Constants.AppConstants.LOG_TYPE_CONTROL, wii, message, ProcessorOperationEnum.UPDATE.getOperation(), startingDate,
					null, fiscalCode, token.getPayload(), null, null, idDoc);
		} else {
			logger.error(Constants.AppConstants.LOG_TYPE_CONTROL, wii, message, ProcessorOperationEnum.UPDATE.getOperation(), startingDate,
					ProcessorOperationEnum.UPDATE.getErrorType(), null, fiscalCode, token.getPayload(), null, null, idDoc);
		}
		return out;
	}

	/** Prefix of the message when the EDSpublished update could not reach INI (network error). */
	public static final String EDS_PUBLISHED_TRANSPORT_ERROR = "TRANSPORT_ERROR";

	/**
	 * Network error towards INI in the cause chain of the EDSpublished update, or null. SOAP faults and Shield
	 * rejections are answers about the request, not network errors.
	 */
	static Throwable findEdsPublishedNetworkCause(final Throwable ex) {
		for (Throwable cause = ex; cause != null; cause = cause.getCause() == cause ? null : cause.getCause()) {
			if (cause instanceof it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldException
					|| cause instanceof javax.xml.ws.soap.SOAPFaultException) {
				return null;
			}
		}
		for (Throwable cause = ex; cause != null; cause = cause.getCause() == cause ? null : cause.getCause()) {
			if (cause instanceof java.net.SocketException || cause instanceof java.net.UnknownHostException
					|| cause instanceof java.net.SocketTimeoutException
					|| cause instanceof com.sun.xml.ws.client.ClientTransportException) {
				return cause;
			}
		}
		return null;
	}

	private static String rootCauseMessage(final Throwable ex) {
		Throwable root = ex;
		while (root.getCause() != null && root.getCause() != root) {
			root = root.getCause();
		}
		// NotFoundException keeps its detail in the ErrorDTO, not in the exception message
		String detail = root instanceof NotFoundException notFound && notFound.getError() != null
				? notFound.getError().getDetail() : root.getMessage();
		return root.getClass().getSimpleName() + (StringUtility.isNullOrEmpty(detail) ? "" : ": " + detail);
	}

}
