package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R156: titolo del DocumentEntry (Name dell'ExtrinsicObject) senza LocalizedString.
 */
@Component
@RequiredArgsConstructor
public class R156NoLocalizedStringPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element extrinsicObject = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        Element name = child(extrinsicObject, "Name");
        while (name.getFirstChild() != null) {
            name.removeChild(name.getFirstChild());
        }
        return cloned;
    }

    /** Primo figlio diretto con il nome locale indicato, {@code null} se non c'è. */
    static Element child(Element parent, String localName) {
        for (Node node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node instanceof Element element && localName.equals(element.getLocalName())) {
                return element;
            }
        }
        return null;
    }
}
