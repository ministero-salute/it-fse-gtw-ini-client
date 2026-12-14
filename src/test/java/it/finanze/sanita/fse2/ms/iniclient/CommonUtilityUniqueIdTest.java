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
package it.finanze.sanita.fse2.ms.iniclient;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import javax.xml.bind.JAXBElement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import it.finanze.sanita.fse2.ms.iniclient.enums.ExternalIdentifierEnum;
import it.finanze.sanita.fse2.ms.iniclient.utility.common.CommonUtility;
import oasis.names.tc.ebxml_regrep.xsd.lcm._3.SubmitObjectsRequest;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.ExtrinsicObjectType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.IdentifiableType;
import oasis.names.tc.ebxml_regrep.xsd.rim._3.RegistryObjectListType;

class CommonUtilityUniqueIdTest {

    private static final String EXPECTED_ID_DOC = "2.16.840.1.113883.2.9.4.3.8^030A04196626647_EROFARM";

    @Test
    @DisplayName("uniqueId presente nell'ExtrinsicObject -> idDoc")
    void extractsUniqueIdFromExtrinsicObject() throws Exception {
        SubmitObjectsRequest request = new SubmitObjectsRequest();
        request.setRegistryObjectList(TestUtility.mockQueryResponse().getRegistryObjectList());

        assertEquals(EXPECTED_ID_DOC, CommonUtility.extractUniqueIdFromSubmitObjectsRequest(request));
    }

    @Test
    @DisplayName("request null o senza RegistryObjectList -> null")
    void nullWhenRequestOrRegistryObjectListMissing() {
        assertNull(CommonUtility.extractUniqueIdFromSubmitObjectsRequest(null));
        assertNull(CommonUtility.extractUniqueIdFromSubmitObjectsRequest(new SubmitObjectsRequest()));
    }

    @Test
    @DisplayName("ExtrinsicObject senza ExternalIdentifier uniqueId -> null")
    void nullWhenUniqueIdMissing() throws Exception {
        RegistryObjectListType registryObjectList = TestUtility.mockQueryResponse().getRegistryObjectList();
        for (JAXBElement<? extends IdentifiableType> element : registryObjectList.getIdentifiable()) {
            if (element.getValue() instanceof ExtrinsicObjectType) {
                ((ExtrinsicObjectType) element.getValue()).getExternalIdentifier().removeIf(
                        ei -> ExternalIdentifierEnum.UnIQUE_ID.getClassificationScheme().equals(ei.getIdentificationScheme()));
            }
        }
        SubmitObjectsRequest request = new SubmitObjectsRequest();
        request.setRegistryObjectList(registryObjectList);

        assertNull(CommonUtility.extractUniqueIdFromSubmitObjectsRequest(request));
    }

    @Test
    @DisplayName("ExternalIdentifier uniqueId con value null -> null, senza eccezioni")
    void nullWhenUniqueIdValueIsNull() throws Exception {
        RegistryObjectListType registryObjectList = TestUtility.mockQueryResponse().getRegistryObjectList();
        for (JAXBElement<? extends IdentifiableType> element : registryObjectList.getIdentifiable()) {
            if (element.getValue() instanceof ExtrinsicObjectType) {
                ((ExtrinsicObjectType) element.getValue()).getExternalIdentifier().stream()
                        .filter(ei -> ExternalIdentifierEnum.UnIQUE_ID.getClassificationScheme().equals(ei.getIdentificationScheme()))
                        .forEach(ei -> ei.setValue(null));
            }
        }
        SubmitObjectsRequest request = new SubmitObjectsRequest();
        request.setRegistryObjectList(registryObjectList);

        assertDoesNotThrow(() -> CommonUtility.extractUniqueIdFromSubmitObjectsRequest(request));
        assertNull(CommonUtility.extractUniqueIdFromSubmitObjectsRequest(request));
    }
}
