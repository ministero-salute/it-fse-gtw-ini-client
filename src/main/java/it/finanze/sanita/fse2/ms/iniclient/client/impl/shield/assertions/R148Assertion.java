package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R148 - Missing SubmissionSetStatus slot for SubmissionSet
 */
@Component
@RequiredArgsConstructor
public class R148Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList associations = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION);
        if (associations == null || associations.getLength() == 0) {
            return ShieldChecks.ok(); // Association assente: è compito di R153
        }
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_SUBMISSION_SET_STATUS);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
