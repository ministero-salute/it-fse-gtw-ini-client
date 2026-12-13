package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R168 - Wrong value of DocumentEntry.serviceStartTime
 * <p>
 * serviceStartTime, se presente, deve essere una data {@code YYYYMMDDhhmmss} valida e non successiva a
 * serviceStopTime. Il confronto tra le due date si fa solo qui, quando entrambe sono presenti e valide: il formato
 * di serviceStopTime è compito di R169.
 */
@Component
@RequiredArgsConstructor
public class R168Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve (un valore vuoto non è consentito) essere una data YYYYMMDDhhmmss valida.
        java.util.List<String> starts = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SERVICE_START_TIME_VALUES);
        for (String value : starts) {
            if (ShieldChecks.parseDtm(value) == null) {
                return ShieldChecks.result(false, null);
            }
        }
        if (starts.isEmpty()) {
            return ShieldChecks.result(true, null); // metadato facoltativo
        }
        // Se è presente anche serviceStopTime (valido), serviceStartTime non deve essere successivo.
        java.time.LocalDateTime start = ShieldChecks.parseDtm(starts.get(0));
        java.time.LocalDateTime stop = ShieldChecks.parseDtm(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SERVICE_STOP_TIME_VALUES));
        return ShieldChecks.result(stop == null || !start.isAfter(stop), null);
    }
}
