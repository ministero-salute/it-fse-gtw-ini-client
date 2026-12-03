package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT10 - Missing attribute Name in assertion: ogni saml2:Attribute dell'AttributeStatement deve avere Name.
 */
@Component
@RequiredArgsConstructor
public class PIT10Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList attributes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_ATTRIBUTES);
        for (int i = 0; attributes != null && i < attributes.getLength(); i++) {
            org.w3c.dom.Element attribute = (org.w3c.dom.Element) attributes.item(i);
            if (!ShieldChecks.present(attribute.getAttribute("Name"))) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
