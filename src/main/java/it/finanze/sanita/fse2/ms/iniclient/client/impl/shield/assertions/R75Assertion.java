package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R75 - Mismatch between DocumentEntry.patientId and DocumentEntry.sourcePatientId.
 */
@Component
@RequiredArgsConstructor
public class R75Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String patientId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_PATIENT_ID_VALUE);
        String sourcePatientId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_SOURCE_PATIENT_ID_VALUE);
        // Devono esserci entrambi: se uno dei due è nullo o vuoto non possono coincidere.
        if (!ShieldChecks.present(patientId) || !ShieldChecks.present(sourcePatientId)) {
            return ShieldChecks.result(false);
        }
        return ShieldChecks.result(patientId.equals(sourcePatientId));
    }
}
