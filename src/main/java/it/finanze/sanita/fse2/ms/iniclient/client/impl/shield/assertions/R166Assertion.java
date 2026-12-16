package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R166 - Wrong value of referendIdList
 * <p>
 * Ogni valore valorizzato dello slot {@code urn:ihe:iti:xds:2013:referenceIdList} dell'ExtrinsicObject deve essere in
 * una delle forme dell'affinity domain (par. 2.14), nel formato CXi {@code ID^^^&OID&ISO^TIPO}:
 * <ul>
 * <li>prescrizione dematerializzata (NRE): {@code [NRE]^^^&2.16.840.1.113883.2.9.4.3.8&ISO^urn:ihe:iti:xds:2013:order};</li>
 * <li>piano terapeutico:
 * {@code [ID]^^^&2.16.840.1.113883.2.9.4.3.14[.REGIONE.STRUTTURA]&ISO^urn:ihe:iti:xds:2013:order};</li>
 * <li>numero di accesso (radiologia):
 * {@code [ACCESSION]^^^&2.16.840.1.113883.2.9.2.[REGIONE].[STRUTTURA o ASL]&ISO^urn:ihe:iti:xds:2013:accession}, con
 * la regione tra {@link ShieldChecks#ORGANIZATION_CODES}.</li>
 * </ul>
 * Lo slot è facoltativo: se è assente, o il valore è vuoto (compito di R14), la regola passa. Nell'aggiornamento
 * (Association {@code HasMember} con lo slot {@code PreviousVersion}) i riferimenti sono quelli letti da INI e la
 * regola non si applica.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R166Assertion extends AbstractShieldAssertion {

    /** Riferimento alla prescrizione dematerializzata (NRE). */
    static final Pattern NRE_ORDER = Pattern.compile(
            "^[^\\^&]+\\^\\^\\^&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.8&ISO\\^urn:ihe:iti:xds:2013:order$");

    /** Riferimento al piano terapeutico, con l'eventuale regione e struttura nell'OID. */
    static final Pattern PIANO_TERAPEUTICO_ORDER = Pattern.compile(
            "^[^\\^&]+\\^\\^\\^&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.14(\\.[0-9A-Za-z]+)*&ISO\\^urn:ihe:iti:xds:2013:order$");

    /** Numero di accesso: OID 2.16.840.1.113883.2.9.2.[REGIONE].[STRUTTURA o ASL]. */
    static final Pattern ACCESSION = Pattern.compile(
            "^[^\\^&]+\\^\\^\\^&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.2\\.(" + ShieldChecks.ORGANIZATION_CODES
                    + ")(\\.[0-9A-Za-z]+)+&ISO\\^urn:ihe:iti:xds:2013:accession$");

    static final List<Pattern> ALLOWED = List.of(NRE_ORDER, PIANO_TERAPEUTICO_ORDER, ACCESSION);

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList previousVersion = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_PREVIOUS_VERSION);
        if (previousVersion != null && previousVersion.getLength() > 0) {
            return ShieldChecks.ok(); // aggiornamento: i riferimenti sono quelli letti da INI
        }
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_REFERENCE_ID_LIST_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R14
            }
            if (ALLOWED.stream().noneMatch(pattern -> pattern.matcher(value).matches())) {
                log.warn("R166: referenceIdList non conforme all'affinity domain: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
