package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R149 - Missing DocumentEntry.status
 * <p>
 * L'attributo {@code status} dell'ExtrinsicObject deve essere presente e valorizzato. Il valore ammesso
 * ({@code urn:oasis:names:tc:ebxml-regrep:StatusType:Approved}) non viene controllato qui: è compito di R158.
 */
@Component
@RequiredArgsConstructor
public class R149Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il valore deve essere presente e non vuoto.
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_STATUS);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
