package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R167 - Wrong value of repositoryUniqueId: it is empty
 * <p>
 * Se lo slot {@code repositoryUniqueId} è presente, deve avere un valore non vuoto. Lo slot assente è compito di R18, il formato di R218.
 */
@Component
@RequiredArgsConstructor
public class R167Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se lo slot manca la regola passa: è compito della regola "Missing".
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_REPOSITORY_UNIQUE_ID);
        if (slots == null || slots.getLength() == 0) {
            return ShieldChecks.result(true, null);
        }
        // Slot presente: deve avere almeno un valore e nessun valore vuoto.
        NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_REPOSITORY_UNIQUE_ID_VALUE);
        if (values == null || values.getLength() == 0) {
            return ShieldChecks.result(false, null);
        }
        for (int i = 0; i < values.getLength(); i++) {
            String value = values.item(i).getTextContent();
            if (!ShieldChecks.present(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
