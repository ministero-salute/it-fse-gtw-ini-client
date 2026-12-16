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
package it.finanze.sanita.fse2.ms.iniclient.service;

import java.util.Date;

import it.finanze.sanita.fse2.ms.iniclient.dto.*;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetDocumentMetadataResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.dto.response.GetReferenceResponseDTO;
import it.finanze.sanita.fse2.ms.iniclient.enums.ProcessorOperationEnum;
import it.finanze.sanita.fse2.ms.iniclient.repository.entity.IniEdsInvocationETY;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.query._3.AdhocQueryResponse;

public interface IIniInvocationSRV {

	IniResponseDTO publishOrReplaceOnIni(String workflowInstanceId, ProcessorOperationEnum operation, IniEdsInvocationETY ety, String edsPublished);

	/**
	 * Esegue una LeafClass ITI-18 per il documento identificato da {@code oid} e restituisce
	 * un DTO strutturato con tutti i metadati (uuid, edsPublished, documentType,
	 * authorInstitution, administrativeRequest, metadata map).
	 * Usato dai flussi Replace e Delete.
	 */
	GetDocumentMetadataResponseDTO getDocumentMetadata(String oid, JWTTokenDTO tokenDTO, String workflowInstanceId);
	
	IniResponseDTO deleteByDocumentId(DeleteRequestDTO deleteRequestDTO);

	IniResponseDTO updateByRequestBody(SubmitObjectsRequest submitObjectRequest, UpdateRequestDTO updateRequestDTO, boolean callUpdateV2);
	
	IniResponseDTO updateOscuramentoByRequestBody(UpdateOscuramentoRequestDTO updateRequestDTO);

	/**
	 * ITI-57 that changes only the urn:ita:fse:2025:EDSpublished metadata of the document.
	 * INI rejections and network errors are answered as esito=false with the error message, never as exceptions.
	 */
	IniResponseDTO updateEdsPublished(String idDoc, UpdateEdsPublishedRequestDTO requestDTO);

    AdhocQueryResponse getMetadata(String oid, JWTTokenDTO tokenDTO);

    GetReferenceResponseDTO getReference(String oid, JWTTokenDTO tokenDTO,String workflowInstanceId);

	GetMergedMetadatiDTO getMergedMetadati(String oidToUpdate,MergedMetadatiRequestDTO updateRequestDTO);
	
	IniEdsInvocationETY findByWII(String workflowInstanceId, final ProcessorOperationEnum operation, Date startingDate);
	
	
}
