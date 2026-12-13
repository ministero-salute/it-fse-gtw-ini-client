package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R176 - Wrong format value of authorPerson
 * <p>
 * Ogni valore valorizzato di {@code authorPerson} dell'author del DocumentEntry deve rispettare il formato XCN
 * ({@code ID^^^^^^^^&OID&ISO}). Il valore vuoto è compito di R175, lo slot assente di R17.
 */
@Component
@RequiredArgsConstructor
public class R176Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_PERSON_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // authorPerson assente o vuoto: è compito di R175/R17
            }
            if (!ShieldChecks.matches(ShieldChecks.XCN, value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
