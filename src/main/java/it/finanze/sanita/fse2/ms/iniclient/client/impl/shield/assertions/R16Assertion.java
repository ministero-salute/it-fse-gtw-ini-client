package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R16 - Missing DocumentEntry.hash
 * <p>
 * Lo slot {@code hash} dell'ExtrinsicObject deve esserci. Il valore vuoto o troppo lungo è compito di R163.
 */
@Component
@RequiredArgsConstructor
public class R16Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Lo slot deve esistere (il valore è compito della regola "it is empty").
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_HASH);
        return ShieldChecks.result(slots != null && slots.getLength() > 0, null);
    }
}
