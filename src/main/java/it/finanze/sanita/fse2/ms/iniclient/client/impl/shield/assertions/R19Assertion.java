package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R19 - Missing DocumentEntry.size
 */
@Component
@RequiredArgsConstructor
public class R19Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il nodo deve esistere.
        org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SIZE);
        return ShieldChecks.result(nodes != null && nodes.getLength() > 0, null);
    }
}
