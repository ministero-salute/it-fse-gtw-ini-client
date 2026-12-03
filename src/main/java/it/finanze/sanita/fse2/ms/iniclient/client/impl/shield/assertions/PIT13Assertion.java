package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT13 - Wrong attribute value of $SUBJECTIDURN$
 */
@Component
@RequiredArgsConstructor
public class PIT13Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve rispettare il formato atteso: un valore vuoto non è consentito.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_SUBJECT_ID_VALUES)) {
            if (!ShieldChecks.matches(ShieldChecks.PATIENT_ID, value)) {
                return ShieldChecks.result(false, java.util.Map.of("$SUBJECTIDURN$", "urn:oasis:names:tc:xacml:1.0:subject:subject-id"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$SUBJECTIDURN$", "urn:oasis:names:tc:xacml:1.0:subject:subject-id"));
    }
}
