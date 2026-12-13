package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R169 - Wrong value of DocumentEntry.serviceStopTime
 * <p>
 * serviceStopTime, se presente, deve essere una data {@code YYYYMMDDhhmmss} valida. Il confronto con
 * serviceStartTime (serviceStopTime non precedente) è compito di R168.
 */
@Component
@RequiredArgsConstructor
public class R169Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve (un valore vuoto non è consentito) essere una data YYYYMMDDhhmmss valida.
        java.util.List<String> stops = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SERVICE_STOP_TIME_VALUES);
        for (String value : stops) {
            if (ShieldChecks.parseDtm(value) == null) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
