package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R226 - Missing DocumentEntry.referenceIdList for SSN Document
 * <p>
 * Per gli erogati generati a partire da una prescrizione dematerializzata la referenceIdList è obbligatoria (affinity
 * domain, par. 2.14). Il caso è un DocumentEntry con {@code healthcareFacilityTypeCode} {@code SistemaTS} e typeCode
 * di erogazione farmaceutica ({@code 60593-1}) o specialistica ({@code 81223-0}): lo slot
 * {@code urn:ihe:iti:xds:2013:referenceIdList} dell'ExtrinsicObject deve essere presente con almeno un valore non vuoto.
 * <p>
 * Per gli altri documenti la regola non si applica e passa. Il formato del valore non viene verificato.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R226Assertion extends AbstractShieldAssertion {

    static final String SISTEMA_TS = "SistemaTS";

    /** typeCode degli erogati: erogazione farmaceutica e specialistica. */
    static final Set<String> EROGATO_TYPE_CODES = Set.of("60593-1", "81223-0");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        boolean sistemaTs = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_FACILITY_CODE_NODE_REPRESENTATION)
                .contains(SISTEMA_TS);
        boolean erogato = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_TYPE_CODE_NODE_REPRESENTATION).stream()
                .anyMatch(EROGATO_TYPE_CODES::contains);
        if (!sistemaTs || !erogato) {
            return ShieldChecks.ok(); // non è un erogato SistemaTS: la regola non si applica
        }
        boolean referenced = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_REFERENCE_ID_LIST_VALUES).stream()
                .anyMatch(ShieldChecks::present);
        if (!referenced) {
            log.warn("R226: erogato SistemaTS senza referenceIdList");
            return ShieldChecks.result(false, null);
        }
        return ShieldChecks.ok();
    }
}
