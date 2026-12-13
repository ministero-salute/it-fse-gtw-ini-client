package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.XMLConstants;
import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT37: rimuove xsi:type dall'AttributeValue di organization-id.
 */
@Component
@RequiredArgsConstructor
public class PIT37MissingPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element value = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SAML_ORGANIZATION_ID_VALUES).item(0);
        value.removeAttributeNS(XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "type");
        return cloned;
    }
}
