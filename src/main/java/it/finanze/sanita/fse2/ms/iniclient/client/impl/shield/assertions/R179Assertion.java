package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.List;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R179 - authorRole specified not known
 * <p>
 * Ogni valore valorizzato di {@code authorRole}, nell'author del DocumentEntry e del SubmissionSet, deve essere tra i
 * ruoli noti ({@link ShieldValueSets#ROLE_CODES}, come {@code RoleEnum}). Un valore vuoto è compito di R177, lo slot
 * o l'author assenti di R17/R219.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R179Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        List<String> values = new ArrayList<>(shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_ROLE_VALUES));
        values.addAll(shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_ROLE_VALUES));
        for (String value : values) {
            if (!ShieldChecks.present(value)) {
                continue; // authorRole vuoto: è compito di R177
            }
            if (!ShieldValueSets.ROLE_CODES.contains(value)) {
                log.warn("R179: authorRole non noto: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
