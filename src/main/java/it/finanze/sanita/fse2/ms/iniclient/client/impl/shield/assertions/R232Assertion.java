package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R232 - Wrong value of Slot documentSigned
 * <p>
 * Ogni valore valorizzato dello slot {@code urn:ita:2022:documentSigned} dell'ExtrinsicObject deve essere uno dei due
 * previsti dall'affinity domain (Tabella 2.22-1), nella forma {@code CODICE^Nome mnemonico}:
 * {@code true^Documento firmato} oppure {@code false^Documento non firmato}.
 * <p>
 * Lo slot assente o il valore vuoto sono compito di R229.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R232Assertion extends AbstractShieldAssertion {

    /** Valori ammessi per documentSigned (Tabella 2.22-1 dell'affinity domain). */
    static final Set<String> DOCUMENT_SIGNED_VALUES = Set.of("true^Documento firmato", "false^Documento non firmato");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_DOCUMENT_SIGNED_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R229
            }
            if (!DOCUMENT_SIGNED_VALUES.contains(value)) {
                log.warn("R232: valore non ammesso per documentSigned: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
