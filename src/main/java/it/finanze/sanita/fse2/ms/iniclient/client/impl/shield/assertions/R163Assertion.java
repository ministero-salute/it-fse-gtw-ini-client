package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R163 - Wrong value of hash: it is empty, or length greater than 256 characters
 * <p>
 * Se lo slot {@code hash} è presente, deve avere un valore non vuoto di al massimo 256 caratteri. Lo slot assente è compito di R16.
 */
@Component
@RequiredArgsConstructor
public class R163Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se lo slot manca la regola passa: è compito della regola "Missing".
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_HASH);
        if (slots == null || slots.getLength() == 0) {
            return ShieldChecks.result(true, null);
        }
        // Slot presente: deve avere almeno un valore e nessun valore vuoto.
        NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.HASH);
        if (values == null || values.getLength() == 0) {
            return ShieldChecks.result(false, null);
        }
        for (int i = 0; i < values.getLength(); i++) {
            String value = values.item(i).getTextContent();
            if (!ShieldChecks.present(value) || value.trim().length() > 256) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
