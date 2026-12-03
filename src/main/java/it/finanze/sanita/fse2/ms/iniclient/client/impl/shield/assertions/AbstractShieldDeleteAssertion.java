package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.config.Constants;

/**
 * Base delle assertion sulla cancellazione (DeleteDocumentSet, {@code RemoveObjectsRequest}).
 * <p>
 * La regola viene valutata solo se {@code wsa:Action} è quella della cancellazione
 * ({@code urn:ihe:iti:xds-b:2010:XDSDeletetWS:DocumentRegistry_DeleteDocumentSetRequest}): sugli altri messaggi passa
 * sempre.
 */
public abstract class AbstractShieldDeleteAssertion extends AbstractShieldAssertion {

	protected final XPathUtility xPathUtility;

	protected AbstractShieldDeleteAssertion(XPathUtility xPathUtility) {
		this.xPathUtility = xPathUtility;
	}

	@Override
	public final AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
		String action = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_WSA_ACTION);
		if (!Constants.IniClientConstants.DELETE_DOCUMENT_ACTION.equals(action)) {
			return ShieldChecks.ok();
		}
		return evaluateDelete(document);
	}

	/** Valutazione della regola su un messaggio di cancellazione. */
	protected abstract AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException;

	/** Numero di nodi selezionati dall'XPath. */
	protected int count(SOAPPart document, EnvelopeXPathEnum xpath) throws XPathExpressionException {
		org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, xpath);
		return nodes == null ? 0 : nodes.getLength();
	}
}
