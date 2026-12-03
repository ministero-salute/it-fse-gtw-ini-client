package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R169 - Wrong value of DocumentEntry.serviceStopTime: data valida e non precedente a serviceStartTime.
 */
@Component
@RequiredArgsConstructor
public class R169Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.util.List<String> stops = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SERVICE_STOP_TIME_VALUES);
        if (stops.isEmpty()) {
            return ShieldChecks.ok();
        }
        java.time.LocalDateTime stop = ShieldChecks.parseDtm(stops.get(0));
        if (stop == null) {
            return ShieldChecks.result(false);
        }
        java.time.LocalDateTime start = ShieldChecks.parseDtm(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SERVICE_START_TIME_VALUES));
        return ShieldChecks.result(start == null || !stop.isBefore(start));
    }
}
