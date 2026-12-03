package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R229 - Wrong value of Slot, the required value is not set: documentSigned
 */
@Component
@RequiredArgsConstructor
public class R229Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il valore deve essere presente e non vuoto.
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_DOCUMENT_SIGNED_VALUES);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
