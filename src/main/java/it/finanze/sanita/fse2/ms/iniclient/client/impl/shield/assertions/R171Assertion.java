package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R171 - Wrong format of DocumentEntry.sourcePatientId
 * <p>
 * Ogni valore valorizzato di {@code sourcePatientId} deve rispettare il formato dell'affinity domain
 * ({@code CF^^^&2.16.840.1.113883.2.9.4.3.2&ISO}). Slot assente e valore vuoto sono compito di R20.
 */
@Component
@RequiredArgsConstructor
public class R171Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SOURCE_PATIENT_ID_VALUE)) {
            if (!ShieldChecks.present(value)) {
                continue; // sourcePatientId assente o vuoto: è compito di R20
            }
            if (!ShieldChecks.matches(ShieldChecks.PATIENT_ID, value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
