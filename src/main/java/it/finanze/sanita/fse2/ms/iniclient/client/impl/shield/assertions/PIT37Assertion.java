package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT37 - Wrong type of $ORGANIZATIONIDURN$ attribute value
 */
@Component
@RequiredArgsConstructor
public class PIT37Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni AttributeValue deve essere dichiarato xsi:type="xs:string".
        org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_ORGANIZATION_ID_VALUES);
        for (int i = 0; nodes != null && i < nodes.getLength(); i++) {
            if (!ShieldChecks.isXsString((org.w3c.dom.Element) nodes.item(i))) {
                return ShieldChecks.result(false, java.util.Map.of("$ORGANIZATIONIDURN$", "urn:oasis:names:tc:xspa:1.0:subject:organization-id"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$ORGANIZATIONIDURN$", "urn:oasis:names:tc:xspa:1.0:subject:organization-id"));
    }
}
