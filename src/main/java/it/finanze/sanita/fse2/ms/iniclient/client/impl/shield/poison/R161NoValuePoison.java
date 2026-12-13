package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R161: lo slot urn:ita:2022:description dell'ExtrinsicObject resta senza valori.
 */
@Component
@RequiredArgsConstructor
public class R161NoValuePoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        NodeList values = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_DE_SLOT_DESCRIPTION_VALUES);
        for (int i = values.getLength() - 1; i >= 0; i--) {
            Node value = values.item(i);
            value.getParentNode().removeChild(value);
        }
        return cloned;
    }
}
