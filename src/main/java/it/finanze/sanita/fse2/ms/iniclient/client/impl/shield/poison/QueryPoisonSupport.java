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
 * Operazioni comuni dei poison sulle query (soap-query-request.xml).
 */
@Component
@RequiredArgsConstructor
public class QueryPoisonSupport {

    private final XPathUtility xPathUtility;

    /** Aggiunge all'AdhocQuery uno Slot con il nome e i valori indicati. */
    public void addSlot(SOAPPart document, String name, String... values) throws XPathExpressionException {
        Element adhocQuery = first(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY);
        String ns = adhocQuery.getNamespaceURI();
        Element slot = document.createElementNS(ns, "Slot");
        slot.setAttribute("name", name);
        Element valueList = document.createElementNS(ns, "ValueList");
        for (String value : values) {
            Element valueElement = document.createElementNS(ns, "Value");
            valueElement.setTextContent(value);
            valueList.appendChild(valueElement);
        }
        slot.appendChild(valueList);
        adhocQuery.appendChild(slot);
    }

    /** Imposta l'id della stored query ({@code AdhocQuery/@id}). */
    public void setQueryId(SOAPPart document, String queryId) throws XPathExpressionException {
        first(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY).setAttribute("id", queryId);
    }

    /** Imposta un attributo sull'AdhocQuery (es. {@code home}). */
    public void setAdhocQueryAttribute(SOAPPart document, String name, String value) throws XPathExpressionException {
        first(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY).setAttribute(name, value);
    }

    /** Imposta un attributo sul ResponseOption (es. {@code returnType}). */
    public void setResponseOptionAttribute(SOAPPart document, String name, String value) throws XPathExpressionException {
        first(document, EnvelopeXPathEnum.SHIELD_RESPONSE_OPTION).setAttribute(name, value);
    }

    /** Rimuove un attributo dal ResponseOption. */
    public void removeResponseOptionAttribute(SOAPPart document, String name) throws XPathExpressionException {
        first(document, EnvelopeXPathEnum.SHIELD_RESPONSE_OPTION).removeAttribute(name);
    }

    /** Aggiunge un ObjectRef all'AdhocQueryRequest. */
    public void addObjectRef(SOAPPart document, String id) throws XPathExpressionException {
        Element adhocQuery = first(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY);
        Element objectRef = document.createElementNS(adhocQuery.getNamespaceURI(), "ObjectRef");
        objectRef.setAttribute("id", id);
        adhocQuery.getParentNode().appendChild(objectRef);
    }

    private Element first(SOAPPart document, EnvelopeXPathEnum xpath) throws XPathExpressionException {
        NodeList nodes = xPathUtility.extractNodes(document, xpath);
        if (nodes == null || nodes.getLength() == 0) {
            throw new IllegalArgumentException("XPath not found: " + xpath.getExpression());
        }
        return (Element) nodes.item(0);
    }
}
