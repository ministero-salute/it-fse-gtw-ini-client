package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R116 - Missing name for SubmissionSet.uniqueId
 */
@Component
@RequiredArgsConstructor
public class R116Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il nodo deve esistere.
        org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID_NAME);
        return ShieldChecks.result(nodes != null && nodes.getLength() > 0, null);
    }
}
