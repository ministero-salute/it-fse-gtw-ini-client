package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R150 - Mismatch between patientId of SubmissionSet and patientId of DocumentEntry.
 */
@Component
@RequiredArgsConstructor
public class R150Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String documentEntry = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_PATIENT_ID_VALUE);
        String submissionSet = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID_VALUE);
        // Devono esserci entrambi: se uno dei due è assente o vuoto non possono coincidere.
        if (!ShieldChecks.present(documentEntry) || !ShieldChecks.present(submissionSet)) {
            return ShieldChecks.result(false);
        }
        return ShieldChecks.result(documentEntry.equals(submissionSet));
    }
}
