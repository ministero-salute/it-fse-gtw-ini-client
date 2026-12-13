package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R159 - Wrong value of entryUUID
 * <p>
 * Come da affinity domain (CONF-10), nella transazione ITI-42 l'entryUUID del DocumentEntry (l'{@code id}
 * dell'ExtrinsicObject) è un identificativo simbolico (es. {@code Document00}, {@code Document01}): è la RDA ad assegnare
 * l'UUID in fase di indicizzazione. Il valore deve quindi iniziare con una lettera e contenere solo lettere, cifre,
 * {@code _}, {@code .} e {@code -}: un {@code urn:uuid:} o un altro URN non è ammesso.
 * <p>
 * Un valore assente o vuoto è compito di R11.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R159Assertion extends AbstractShieldAssertion {

    /** Identificativo simbolico: inizia con una lettera, senza spazi né {@code :}. */
    static final Pattern SYMBOLIC_ID = Pattern.compile("^[A-Za-z][A-Za-z0-9_.-]*$");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_ID)) {
            if (!ShieldChecks.present(value)) {
                continue; // entryUUID assente o vuoto: è compito di R11
            }
            if (!ShieldChecks.matches(SYMBOLIC_ID, value)) {
                log.warn("R159: entryUUID del DocumentEntry non simbolico: '{}'", value);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
