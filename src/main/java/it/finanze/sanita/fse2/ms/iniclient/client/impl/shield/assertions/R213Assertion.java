package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R213 - Wrong value format of SubmissionSet.sourceId name
 */
@Component
@RequiredArgsConstructor
public class R213Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore deve (un valore vuoto non è consentito) essere XDSSubmissionSet.sourceId.
        java.util.List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID_NAME_VALUE);
        // Il valore è obbligatorio: se manca la regola fallisce.
        if (values.isEmpty()) {
            return ShieldChecks.result(false, null);
        }
        for (String value : values) {
            if (!"XDSSubmissionSet.sourceId".equals(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
