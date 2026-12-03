package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT16 - Wrong attribute value of $ACTIONIDURN$
 */
@Component
@RequiredArgsConstructor
public class PIT16Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve appartenere al value set ACTION_ID: un valore vuoto non è consentito.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_ACTION_ID_VALUES)) {
            if (!ShieldValueSets.ACTION_ID_CODES.contains(value)) {
                return ShieldChecks.result(false, java.util.Map.of("$ACTIONIDURN$", "urn:oasis:names:tc:xacml:1.0:action:action-id"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$ACTIONIDURN$", "urn:oasis:names:tc:xacml:1.0:action:action-id"));
    }
}
