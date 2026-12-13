package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R62: aggiunge al ExtrinsicObject la Classification limitedMetadata con un classifiedObject diverso
 * dall'id del ExtrinsicObject.
 */
@Component
@RequiredArgsConstructor
public class R62Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element extrinsicObject = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        Element limitedMetadata = cloned.createElementNS(extrinsicObject.getNamespaceURI(), "Classification");
        limitedMetadata.setAttribute("id", "IdLimitedMetadata");
        limitedMetadata.setAttribute("classificationNode", "urn:uuid:ab9b591b-83ab-4d03-8f5d-f93b1fb92e85");
        limitedMetadata.setAttribute("objectType", "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification");
        limitedMetadata.setAttribute("classifiedObject", "Document2");
        extrinsicObject.insertBefore(limitedMetadata, xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION).item(0));
        return cloned;
    }
}
