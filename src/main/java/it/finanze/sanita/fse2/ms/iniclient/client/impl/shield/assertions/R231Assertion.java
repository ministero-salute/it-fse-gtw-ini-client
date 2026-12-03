package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R231 - Wrong value of Slot administrativeRequest: ogni valore CODICE^Descrizione con un codice ammesso.
 */
@Component
@RequiredArgsConstructor
public class R231Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_ADMINISTRATIVE_REQUEST_VALUES)) {
            String code = value.contains("^") ? value.substring(0, value.indexOf('^')) : value;
            if (!ShieldValueSets.ADMINISTRATIVE_REQUEST_CODES.contains(code)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
