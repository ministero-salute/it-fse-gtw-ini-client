package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R35 - Wrong value of DocumentEntry.confidentialityCode
 */
@Component
@RequiredArgsConstructor
public class R35Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore deve (un valore vuoto non è consentito) appartenere al value set CONFIDENTIALITY_CODE.
        java.util.List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_NODE_REPRESENTATION);
        // Il valore è obbligatorio: se manca la regola fallisce.
        if (values.isEmpty()) {
            return ShieldChecks.result(false, null);
        }
        for (String value : values) {
            if (!ShieldValueSets.CONFIDENTIALITY_CODE_CODES.contains(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
