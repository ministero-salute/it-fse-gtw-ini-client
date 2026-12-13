package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R182: aggiunge all'author del SubmissionSet lo slot authorTelecommunication con un valore vuoto.
 */
@Component
@RequiredArgsConstructor
public class R182SubmissionSetPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element author = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION).item(0);
        String ns = author.getNamespaceURI();
        Element slot = cloned.createElementNS(ns, "Slot");
        slot.setAttribute("name", "authorTelecommunication");
        Element valueList = cloned.createElementNS(ns, "ValueList");
        Element value = cloned.createElementNS(ns, "Value");
        valueList.appendChild(value);
        slot.appendChild(valueList);
        author.appendChild(slot);
        return cloned;
    }
}
