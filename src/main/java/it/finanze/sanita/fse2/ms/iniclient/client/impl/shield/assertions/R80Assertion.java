package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R80 - Wrong value of DocumentEntry.uniqueId
 * <p>
 * Come da affinity domain (par. 2.20, CONF-18), {@code XDSDocumentEntry.uniqueId} deve essere in una di queste forme,
 * con l'eventuale prefisso {@code urn:oid:}:
 * <ul>
 * <li>documenti di un FSE regionale: {@code 2.16.840.1.113883.2.9.2.[REGIONE/MDS/SASN].4.4^X}, dove il codice è
 * uno di {@link ShieldChecks#ORGANIZATION_CODES} (senza zeri iniziali, es. 080 → 80) oppure il codice del Gateway
 * {@value #GATEWAY_CODE} (tabella dei codici di organizzazione dell'affinity domain), e X identifica l'istanza di
 * documento;</li>
 * <li>documenti di Sistema TS: {@code 2.16.840.1.113883.2.9.4.3.8^Y}, dove Y identifica l'istanza di documento (es.
 * l'NRE).</li>
 * </ul>
 * X e Y devono essere valorizzati e non contenere altri {@code ^}.
 * <p>
 * Un valore vuoto è compito di R200; l'ExternalIdentifier o l'attributo {@code value} assenti di R84.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R80Assertion extends AbstractShieldAssertion {

    /** Codice di organizzazione del Gateway (affinity domain, tabella dei codici: 950 Gateway). */
    static final String GATEWAY_CODE = "950";

    /** uniqueId di un documento gestito da un FSE regionale, da MDS, da SASN o dal Gateway. */
    static final Pattern REGIONAL_UNIQUE_ID = Pattern.compile(
            "^(urn:oid:)?2\\.16\\.840\\.1\\.113883\\.2\\.9\\.2\\.(" + ShieldChecks.ORGANIZATION_CODES + "|" + GATEWAY_CODE
                    + ")\\.4\\.4\\^[^\\^]+$");

    /** uniqueId di un documento gestito da Sistema TS. */
    static final Pattern SISTEMA_TS_UNIQUE_ID = Pattern.compile(
            "^(urn:oid:)?2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.8\\^[^\\^]+$");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // ExternalIdentifier o attributo value assenti: è compito di R84.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID_VALUE)) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R200
            }
            if (!ShieldChecks.matches(REGIONAL_UNIQUE_ID, value) && !ShieldChecks.matches(SISTEMA_TS_UNIQUE_ID, value)) {
                log.warn("R80: DocumentEntry.uniqueId non conforme all'affinity domain: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
