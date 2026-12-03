package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R40 - Wrong value of DocumentEntry.eventCodeList
 */
@Component
@RequiredArgsConstructor
public class R40Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve (un valore vuoto non è consentito) appartenere al value set EVENT_CODE.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_NODE_REPRESENTATION)) {
            if (!ShieldValueSets.EVENT_CODE_CODES.contains(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
