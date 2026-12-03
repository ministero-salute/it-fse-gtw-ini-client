package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R11 - Missing DocumentEntry.entryUUID
 */
@Component
@RequiredArgsConstructor
public class R11Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il valore deve essere presente e non vuoto.
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_ID);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
