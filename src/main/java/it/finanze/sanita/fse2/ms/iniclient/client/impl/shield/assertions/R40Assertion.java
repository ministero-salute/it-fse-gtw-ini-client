package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R40 - Wrong value of DocumentEntry.eventCodeList
 * <p>
 * Ogni codice valorizzato dell'eventCodeList (il {@code nodeRepresentation} di ogni Classification
 * {@code urn:uuid:2c6b8cb7-…}) deve essere tra gli atti clinici ammessi ({@link ShieldValueSets#EVENT_CODE_CODES}).
 * <p>
 * L'eventCodeList è facoltativa: se non ci sono atti clinici la regola passa. Un codice vuoto o assente è compito di
 * R210.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R40Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se l'eventCodeList è assente non ci sono valori da verificare e la regola passa.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_NODE_REPRESENTATION)) {
            if (!ShieldChecks.present(value)) {
                continue; // codice vuoto: è compito di R210
            }
            if (!ShieldValueSets.EVENT_CODE_CODES.contains(value)) {
                log.warn("R40: atto clinico non ammesso: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
