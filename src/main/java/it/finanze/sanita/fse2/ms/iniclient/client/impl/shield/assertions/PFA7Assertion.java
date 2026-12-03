package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFA7 - Missing patient id in body message: sourcePatientId e patientId di DocumentEntry e SubmissionSet devono esserci.
 */
@Component
@RequiredArgsConstructor
public class PFA7Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        boolean sourcePatientId = ShieldChecks.present(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_SOURCE_PATIENT_ID_VALUE));
        boolean documentEntry = ShieldChecks.present(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_PATIENT_ID_VALUE));
        boolean submissionSet = ShieldChecks.present(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID_VALUE));
        return ShieldChecks.result(sourcePatientId && documentEntry && submissionSet);
    }
}
