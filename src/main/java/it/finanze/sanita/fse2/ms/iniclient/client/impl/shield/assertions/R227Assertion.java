package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R227 - Mismatch between the value of XDSDocumentEntry.confidentialityCode and XDSDocumentEntry.eventCodeList, or
 * between XDSDocumentEntry.eventCodeList and Diagnosis code for the prescription.
 * <p>
 * Si verifica la prima parte, la coerenza tra confidentialityCode ed eventCodeList (affinity domain, par. 2.5 e 2.7):
 * <ul>
 * <li>un documento a maggior tutela dell'anonimato ({@code confidentialityCode} {@code V}) va creato oscurato
 * ({@code P99}) oppure, se l'assistito chiede di de-oscurarlo, con {@code P00}: l'eventCodeList deve contenerne uno;</li>
 * <li>{@code P00} (de-oscuramento in alimentazione) è ammesso solo per un documento {@code V}.</li>
 * </ul>
 * La regola vale all'atto della creazione (e della sostituzione): nell'aggiornamento V1 l'Association {@code HasMember}
 * ha lo slot {@code PreviousVersion}, e in quel caso la regola passa, perché l'assistito può aver de-oscurato il
 * documento togliendo {@code P99}. La seconda parte (coerenza con la diagnosi della prescrizione) dipende dalla
 * prescrizione, che il gateway non conosce, e non viene verificata.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R227Assertion extends AbstractShieldAssertion {

    static final String VERY_RESTRICTED = "V";
    static final String DE_OSCURAMENTO = "P00";
    /** Atti clinici ammessi per un documento V alla creazione: oscurato (P99) o de-oscurato (P00). */
    static final Set<String> MAGGIOR_TUTELA_EVENT_CODES = Set.of("P99", DE_OSCURAMENTO);

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList previousVersion = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_PREVIOUS_VERSION);
        if (previousVersion != null && previousVersion.getLength() > 0) {
            return ShieldChecks.ok(); // aggiornamento: l'oscuramento può essere stato modificato dall'assistito
        }
        boolean veryRestricted = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_NODE_REPRESENTATION)
                .contains(VERY_RESTRICTED);
        List<String> eventCodes = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_NODE_REPRESENTATION);
        if (veryRestricted && eventCodes.stream().noneMatch(MAGGIOR_TUTELA_EVENT_CODES::contains)) {
            log.warn("R227: documento a maggior tutela (V) senza P99 o P00 nell'eventCodeList: {}", eventCodes);
            return ShieldChecks.result(false, null);
        }
        if (!veryRestricted && eventCodes.contains(DE_OSCURAMENTO)) {
            log.warn("R227: P00 (de-oscuramento in alimentazione) su un documento non a maggior tutela");
            return ShieldChecks.result(false, null);
        }
        return ShieldChecks.ok();
    }
}
