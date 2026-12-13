package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R161 - Wrong value of comments: it is empty
 * <p>
 * Il metadato comments deriva dal campo {@code descriptions} della request body, inviato nello slot
 * {@code urn:ita:2022:description} dell'ExtrinsicObject. Viene trattato come obbligatorio: lo slot deve essere presente,
 * avere almeno un valore e nessun valore vuoto. Il contenuto del valore non viene verificato.
 */
@Component
@RequiredArgsConstructor
public class R161Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_DESCRIPTION);
        if (slots == null || slots.getLength() == 0) {
            return ShieldChecks.result(false, null); // metadato obbligatorio: lo slot deve esserci
        }
        NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_SLOT_DESCRIPTION_VALUES);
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
