package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R158 - Wrong value of DocumentEntry.status
 * <p>
 * Se l'attributo {@code status} dell'ExtrinsicObject è valorizzato, deve essere
 * {@code urn:oasis:names:tc:ebxml-regrep:StatusType:Approved}. Un attributo assente o vuoto non viene segnalato qui:
 * è compito di R149.
 */
@Component
@RequiredArgsConstructor
public class R158Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_STATUS)) {
            if (!ShieldChecks.present(value)) {
                continue; // status assente o vuoto: è compito di R149
            }
            if (!"urn:oasis:names:tc:ebxml-regrep:StatusType:Approved".equals(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
