package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R19 - Missing DocumentEntry.size
 * <p>
 * Lo slot {@code size} dell'ExtrinsicObject deve esserci. Il valore vuoto è compito di R170.
 */
@Component
@RequiredArgsConstructor
public class R19Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Lo slot deve esistere (il valore è compito della regola "it is empty").
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SIZE);
        return ShieldChecks.result(slots != null && slots.getLength() > 0, null);
    }
}
