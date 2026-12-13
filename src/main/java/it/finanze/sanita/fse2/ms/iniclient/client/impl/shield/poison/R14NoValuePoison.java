package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R14: lascia lo slot urn:ita:2017:repository-type (conservazione a norma) senza valori.
 */
@Component
@RequiredArgsConstructor
public class R14NoValuePoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        NodeList slots = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST_SLOTS);
        for (int i = 0; i < slots.getLength(); i++) {
            Element slot = (Element) slots.item(i);
            if ("urn:ita:2017:repository-type".equals(slot.getAttribute("name"))) {
                NodeList values = slot.getElementsByTagNameNS("*", "Value");
                for (int v = values.getLength() - 1; v >= 0; v--) {
                    Node value = values.item(v);
                    value.getParentNode().removeChild(value);
                }
            }
        }
        return cloned;
    }
}
