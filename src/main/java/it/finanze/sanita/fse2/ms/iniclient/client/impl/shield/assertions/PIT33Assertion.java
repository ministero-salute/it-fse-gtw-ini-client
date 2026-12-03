package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT33 - Wrong attribute value of $CONSENTURN$
 */
@Component
@RequiredArgsConstructor
public class PIT33Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve appartenere al value set CONSENT: un valore vuoto non è consentito.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_CONSENT_VALUES)) {
            if (!ShieldValueSets.CONSENT_CODES.contains(value)) {
                return ShieldChecks.result(false, java.util.Map.of("$CONSENTURN$", "urn:oasis:names:tc:xspa:1.0:resource:patient:consent"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$CONSENTURN$", "urn:oasis:names:tc:xspa:1.0:resource:patient:consent"));
    }
}
