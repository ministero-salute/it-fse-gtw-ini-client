package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R177 - Wrong value of authorRole: it is empty
 */
@Component
@RequiredArgsConstructor
public class R177Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se il valore c'è, non deve essere vuoto.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_ROLE_VALUES)) {
            if (!ShieldChecks.present(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
