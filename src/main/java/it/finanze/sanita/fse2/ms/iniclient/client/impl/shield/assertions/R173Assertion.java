package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R173 - Wrong value of authorInstitution.
 * <p>
 * Oltre al formato XON (R174), ogni authorInstitution del DocumentEntry e del SubmissionSet deve avere i componenti
 * valorizzati: {@code NOME^^^^^&OID&ISO^^^^IDENTIFICATIVO}, con nome della struttura e identificativo non vuoti e
 * l'assigning authority tra gli OID dei sistemi di codifica delle strutture sanitarie
 * ({@link ShieldValueSets#HEALTHCARE_ORGANIZATION_OIDS}, Tabella 5.2-1 dell'affinity domain). Che la struttura indicata esista lo può verificare solo il sistema che riceve.
 * Se lo slot non è presente la regola passa: l'assenza è verificata da R17/R219.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R173Assertion extends AbstractShieldAssertion {

    /** {@code NOME^^^^^&OID&ISO^^^^IDENTIFICATIVO}: gruppo 1 nome, 2 OID, 3 identificativo. */
    static final Pattern AUTHOR_INSTITUTION = Pattern.compile("^([^\\^&]+)\\^{5}&([^&]*)&ISO\\^{4}([^\\^&]+)$");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        List<String> values = new ArrayList<>(shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_INSTITUTION_VALUES));
        values.addAll(shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_INSTITUTION_VALUES));
        for (String value : values) {
            if (!isValid(value)) {
                log.warn("R173: authorInstitution non valido: '{}'", value);
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }

    private static boolean isValid(String value) {
        Matcher matcher = AUTHOR_INSTITUTION.matcher(value == null ? "" : value.trim());
        return matcher.matches()
                && ShieldChecks.present(matcher.group(1))
                && ShieldValueSets.HEALTHCARE_ORGANIZATION_OIDS.contains(matcher.group(2).trim())
                && ShieldChecks.present(matcher.group(3));
    }
}
