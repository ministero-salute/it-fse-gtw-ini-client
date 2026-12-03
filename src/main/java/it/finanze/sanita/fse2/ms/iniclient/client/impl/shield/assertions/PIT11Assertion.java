package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT11 - Wrong NameFormat for $ATTRIBUTE_NAME$: basic per SubjectApplicationId/Vendor/Version e SubjectAuthenticator, uri per gli altri.
 */
@Component
@RequiredArgsConstructor
public class PIT11Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.util.Set<String> basic = java.util.Set.of("SubjectApplicationId", "SubjectApplicationVendor",
                "SubjectApplicationVersion", "SubjectAuthenticator");
        org.w3c.dom.NodeList attributes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_ATTRIBUTES);
        for (int i = 0; attributes != null && i < attributes.getLength(); i++) {
            org.w3c.dom.Element attribute = (org.w3c.dom.Element) attributes.item(i);
            String name = attribute.getAttribute("Name");
            String expected = basic.contains(name)
                    ? "urn:oasis:names:tc:SAML:2.0:attrname-format:basic"
                    : "urn:oasis:names:tc:SAML:2.0:attrname-format:uri";
            if (!expected.equals(attribute.getAttribute("NameFormat").trim())) {
                return ShieldChecks.result(false, java.util.Map.of("$ATTRIBUTE_NAME$", name));
            }
        }
        return ShieldChecks.ok();
    }
}
