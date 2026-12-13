package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R45 - Wrong value of DocumentEntry.formatCode
 * <p>
 * Ogni formatCode valorizzato (il {@code nodeRepresentation} della Classification {@code urn:uuid:a09d5840-…}) deve
 * essere tra i codici ammessi ({@link ShieldValueSets#FORMAT_CODE_CODES}, gli stessi di {@code LowLevelDocEnum} del
 * gateway).
 * <p>
 * Se la Classification formatCode è assente o il codice non è valorizzato la regola passa: è compito di R65 e R192.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R45Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_FORMAT_CODE_NODE_REPRESENTATION)) {
            if (!ShieldChecks.present(value)) {
                continue; // formatCode non valorizzato: è compito di R65 / R192
            }
            if (!ShieldValueSets.FORMAT_CODE_CODES.contains(value)) {
                log.warn("R45: formatCode non ammesso: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
