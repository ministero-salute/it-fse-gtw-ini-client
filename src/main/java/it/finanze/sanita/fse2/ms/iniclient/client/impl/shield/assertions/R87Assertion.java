package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R87 - Missing SubmissionSet.submissionTime
 * <p>
 * Lo slot {@code submissionTime} del RegistryPackage deve esserci ed essere valorizzato. Il formato del valore
 * (data {@code YYYYMMDDhhmmss}) non viene controllato qui: è compito di R203.
 */
@Component
@RequiredArgsConstructor
public class R87Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Lo slot deve esistere.
        org.w3c.dom.NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_TIME);
        if (slots == null || slots.getLength() == 0) {
            return ShieldChecks.result(false, null);
        }
        // Deve avere almeno un valore non vuoto (il formato non viene verificato).
        org.w3c.dom.NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_TIME_VALUE);
        for (int i = 0; values != null && i < values.getLength(); i++) {
            if (ShieldChecks.present(values.item(i).getTextContent())) {
                return ShieldChecks.result(true, null);
            }
        }
        return ShieldChecks.result(false, null);
    }
}
