package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R162 - Wrong value of DocumentEntry.creationTime
 * <p>
 * Ogni valore valorizzato dello slot {@code creationTime} deve essere una data {@code YYYYMMDDhhmmss} valida. Uno
 * slot assente o un valore vuoto non vengono segnalati qui: sono compito di R15.
 */
@Component
@RequiredArgsConstructor
public class R162Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_CREATION_TIME_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // creationTime assente o vuoto: è compito di R15
            }
            if (ShieldChecks.parseDtm(value) == null) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
