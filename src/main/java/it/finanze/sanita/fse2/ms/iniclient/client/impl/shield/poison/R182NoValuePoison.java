package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R182: aggiunge all'author del DocumentEntry lo slot authorTelecommunication senza valori.
 */
@Component
@RequiredArgsConstructor
public class R182NoValuePoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element author = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION).item(0);
        String ns = author.getNamespaceURI();
        Element slot = cloned.createElementNS(ns, "Slot");
        slot.setAttribute("name", "authorTelecommunication");
        Element valueList = cloned.createElementNS(ns, "ValueList");
        slot.appendChild(valueList);
        author.appendChild(slot);
        return cloned;
    }
}
