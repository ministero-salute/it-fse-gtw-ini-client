package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R171 - Wrong format of DocumentEntry.sourcePatientId
 */
@Component
@RequiredArgsConstructor
public class R171Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore deve (un valore vuoto non è consentito) rispettare il formato atteso.
        java.util.List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SOURCE_PATIENT_ID_VALUE);
        // Il valore è obbligatorio: se manca la regola fallisce.
        if (values.isEmpty()) {
            return ShieldChecks.result(false, null);
        }
        for (String value : values) {
            if (!ShieldChecks.matches(ShieldChecks.PATIENT_ID, value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
