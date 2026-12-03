package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Operazioni comuni dei poison sulla cancellazione (soap-delete-request.xml).
 */
@Component
@RequiredArgsConstructor
public class DeletePoisonSupport {

    private final XPathUtility xPathUtility;

    /** Rimuove tutti i nodi selezionati dall'XPath. */
    public void removeAll(SOAPPart document, EnvelopeXPathEnum xpath) throws XPathExpressionException {
        NodeList nodes = xPathUtility.extractNodes(document, xpath);
        for (int i = nodes.getLength() - 1; i >= 0; i--) {
            nodes.item(i).getParentNode().removeChild(nodes.item(i));
        }
    }

    /** Aggiunge un ObjectRef all'ObjectRefList; con {@code id} null l'ObjectRef non ha l'attributo id. */
    public void addObjectRef(SOAPPart document, String id) throws XPathExpressionException {
        Element list = (Element) xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REF_LIST).item(0);
        Element ref = document.createElementNS(list.getNamespaceURI(), "ObjectRef");
        if (id != null) {
            ref.setAttribute("id", id);
        }
        list.appendChild(ref);
    }

    /** Imposta l'id del primo ObjectRef. */
    public void setFirstObjectRefId(SOAPPart document, String id) throws XPathExpressionException {
        ((Element) xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS).item(0)).setAttribute("id", id);
    }

    /** Rimuove l'id del primo ObjectRef. */
    public void removeFirstObjectRefId(SOAPPart document) throws XPathExpressionException {
        ((Element) xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS).item(0)).removeAttribute("id");
    }
}
