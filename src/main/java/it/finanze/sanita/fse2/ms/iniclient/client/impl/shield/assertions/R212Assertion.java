package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R212 - Wrong value format of SubmissionSet.patientId name
 */
@Component
@RequiredArgsConstructor
public class R212Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore deve (un valore vuoto non è consentito) essere XDSSubmissionSet.patientId.
        java.util.List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID_NAME_VALUE);
        // Il valore è obbligatorio: se manca la regola fallisce.
        if (values.isEmpty()) {
            return ShieldChecks.result(false, null);
        }
        for (String value : values) {
            if (!"XDSSubmissionSet.patientId".equals(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
