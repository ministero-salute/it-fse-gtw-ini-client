package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R230 - Wrong value of Slot, the required value is not set: SubjectApplication
 * <p>
 * Lo slot {@code urn:ihe:iti:xds:2024:SubjectApplication} è obbligatorio per il FSE 2.0 ma opzionale nel transitorio
 * (Affinity Domain 2.6.4, par. 2.25): se è assente la regola passa (es. aggiornamento di metadati letti da INI che non
 * lo contengono). Se è presente deve avere almeno un valore e nessun valore vuoto. Il formato
 * {@code SubjectApplicationId^SubjectApplicationVendor^SubjectApplicationVersion} è compito di R233.
 */
@Component
@RequiredArgsConstructor
public class R230Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Slot assente: il metadato è opzionale nel transitorio, la regola passa.
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION);
        if (slots == null || slots.getLength() == 0) {
            return ShieldChecks.ok();
        }
        // Slot presente: almeno un valore, e nessun valore vuoto.
        NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_SUBJECT_APPLICATION_VALUES);
        if (values == null || values.getLength() == 0) {
            return ShieldChecks.result(false, null);
        }
        for (int i = 0; i < values.getLength(); i++) {
            if (!ShieldChecks.present(values.item(i).getTextContent())) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
