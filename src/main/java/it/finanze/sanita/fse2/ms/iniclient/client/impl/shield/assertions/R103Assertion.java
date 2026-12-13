package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R103 - Wrong value of SubmissionSet.patientId
 */
@Component
@RequiredArgsConstructor
public class R103Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore deve (un valore vuoto non è consentito) rispettare il formato atteso.
        java.util.List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID_VALUE);
        // ExternalIdentifier o attributo value assenti: è compito di R117.
        if (values.isEmpty()) {
            return ShieldChecks.result(true, null);
        }
        for (String value : values) {
            if (!ShieldChecks.matches(ShieldChecks.PATIENT_ID, value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
