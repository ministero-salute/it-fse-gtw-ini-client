package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R203 - Wrong format of SubmissionSet.submissionTime
 * <p>
 * Ogni valore valorizzato dello slot {@code submissionTime} deve essere una data {@code YYYYMMDDhhmmss} valida. Slot assente e valore vuoto sono compito di R87.
 */
@Component
@RequiredArgsConstructor
public class R203Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_TIME_VALUE)) {
            if (!ShieldChecks.present(value)) {
                continue; // assente o vuoto: è compito di R87
            }
            if (!(ShieldChecks.parseDtm(value) != null)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
