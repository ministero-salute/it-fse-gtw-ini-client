package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R97: aggiunge al RegistryPackage la Classification limitedMetadata con il classifiedObject vuoto.
 */
@Component
@RequiredArgsConstructor
public class R97EmptyPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element registryPackage = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE).item(0);
        Element limitedMetadata = cloned.createElementNS(registryPackage.getNamespaceURI(), "Classification");
        limitedMetadata.setAttribute("id", "IdSubmissionSetLimitedMetadata");
        limitedMetadata.setAttribute("classificationNode", "urn:uuid:5003a9db-8d8d-49e6-bf0c-990e34ac7707");
        limitedMetadata.setAttribute("objectType", "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification");
        limitedMetadata.setAttribute("classifiedObject", "");
        registryPackage.insertBefore(limitedMetadata,
                xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION).item(0));
        return cloned;
    }
}
