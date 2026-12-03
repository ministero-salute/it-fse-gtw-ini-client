package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.List;

import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * Operazioni XPath aggiuntive usate dalle nuove assertion e dai nuovi poison dello shield.
 * Si appoggia a {@link XPathUtility} senza modificarla.
 */
@Component
@RequiredArgsConstructor
public class ShieldXPathSupport {

	private final XPathUtility xPathUtility;

	/**
	 * Testi (trimmati) di tutti i nodi selezionati dall'XPath, nell'ordine del documento.
	 */
	public List<String> extractAll(Node node, EnvelopeXPathEnum xpathEnum) throws XPathExpressionException {
		NodeList nodes = xPathUtility.extractNodes(node, xpathEnum);
		List<String> out = new ArrayList<>();
		for (int i = 0; nodes != null && i < nodes.getLength(); i++) {
			String value = nodes.item(i).getTextContent();
			out.add(value == null ? "" : value.trim());
		}
		return out;
	}

	/**
	 * Imposta (o crea) un attributo sul primo elemento selezionato dall'XPath. Usato dai poison.
	 */
	public void setAttribute(Node node, EnvelopeXPathEnum xpathEnum, String attributeName, String value)
			throws XPathExpressionException {
		first(node, xpathEnum).setAttribute(attributeName, value);
	}

	/**
	 * Rimuove un attributo dal primo elemento selezionato dall'XPath. Usato dai poison.
	 */
	public void removeAttribute(Node node, EnvelopeXPathEnum xpathEnum, String attributeName)
			throws XPathExpressionException {
		first(node, xpathEnum).removeAttribute(attributeName);
	}

	/**
	 * Imposta un attributo con namespace (es. {@code xsi:type}) sul primo elemento selezionato. Usato dai poison.
	 */
	public void setAttributeNS(Node node, EnvelopeXPathEnum xpathEnum, String namespace, String qualifiedName, String value)
			throws XPathExpressionException {
		first(node, xpathEnum).setAttributeNS(namespace, qualifiedName, value);
	}

	/**
	 * Imposta un attributo sul primo figlio con il nome locale indicato, sotto il primo nodo selezionato
	 * (es. {@code LocalizedString/@value} sotto un {@code Name}). Usato dai poison.
	 */
	public void setChildAttribute(Node node, EnvelopeXPathEnum xpathEnum, String childLocalName, String attributeName,
			String value) throws XPathExpressionException {
		Element parent = first(node, xpathEnum);
		for (Node child = parent.getFirstChild(); child != null; child = child.getNextSibling()) {
			if (child instanceof Element element && childLocalName.equals(element.getLocalName())) {
				element.setAttribute(attributeName, value);
				return;
			}
		}
		throw new IllegalArgumentException("Child " + childLocalName + " not found under: " + xpathEnum.getExpression());
	}

	private Element first(Node node, EnvelopeXPathEnum xpathEnum) throws XPathExpressionException {
		NodeList nodes = xPathUtility.extractNodes(node, xpathEnum);
		if (nodes == null || nodes.getLength() == 0 || !(nodes.item(0) instanceof Element element)) {
			throw new IllegalArgumentException("XPath not found: " + xpathEnum.getExpression());
		}
		return element;
	}
}
