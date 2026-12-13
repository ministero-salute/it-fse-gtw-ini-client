package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R109 - Wrong value of SubmissionSet.sourceId
 * <p>
 * {@code XDSSubmissionSet.sourceId} è l'OID dell'organizzazione che custodisce il documento:
 * {@code 2.16.840.1.113883.2.9.2.[CODICE]}, dove il codice è quello di una regione o provincia autonoma, di MDS o di
 * SASN, senza zeri iniziali (vedi {@link ShieldChecks#ORGANIZATION_CODES}; es. Emilia-Romagna
 * {@code 2.16.840.1.113883.2.9.2.80}). È il valore che costruisce il gateway da {@code subject_organization_id}.
 * <p>
 * Un valore vuoto è compito di R206; l'ExternalIdentifier o l'attributo {@code value} assenti di R118.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R109Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // ExternalIdentifier o attributo value assenti: è compito di R118.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID_VALUE)) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R206
            }
            if (!ShieldChecks.matches(ShieldChecks.SOURCE_ID, value)) {
                log.warn("R109: SubmissionSet.sourceId non conforme: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
