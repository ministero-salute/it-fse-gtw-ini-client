package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT35 - Wrong attribute value of $ROLEURN$
 */
@Component
@RequiredArgsConstructor
public class PIT35Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve appartenere al value set ROLE: un valore vuoto non è consentito.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_ROLE_VALUES)) {
            if (!ShieldValueSets.ROLE_CODES.contains(value)) {
                return ShieldChecks.result(false, java.util.Map.of("$ROLEURN$", "urn:oasis:names:tc:xacml:2.0:subject:role"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$ROLEURN$", "urn:oasis:names:tc:xacml:2.0:subject:role"));
    }
}
