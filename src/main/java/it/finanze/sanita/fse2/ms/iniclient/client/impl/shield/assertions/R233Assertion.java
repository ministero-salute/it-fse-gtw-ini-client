package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R233 - Wrong value of Slot SubjectApplication
 * <p>
 * Ogni valore valorizzato dello slot {@code urn:ihe:iti:xds:2024:SubjectApplication} deve essere nel formato
 * {@code SubjectApplicationId^SubjectApplicationVendor^SubjectApplicationVersion}: tre componenti non vuote separate da
 * due {@code ^}. L'affinity domain non definisce regole di valorizzazione per le singole componenti, quindi il loro
 * contenuto non viene verificato.
 * <p>
 * Lo slot assente (opzionale nel transitorio) e il valore vuoto sono compito di R230.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R233Assertion extends AbstractShieldAssertion {

    /** Formato SubjectApplicationId^SubjectApplicationVendor^SubjectApplicationVersion, tre componenti non vuote. */
    static final Pattern SUBJECT_APPLICATION = Pattern.compile("^[^\\^]+\\^[^\\^]+\\^[^\\^]+$");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R230
            }
            if (!ShieldChecks.matches(SUBJECT_APPLICATION, value)) {
                log.warn("R233: SubjectApplication non nel formato id^vendor^version: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
