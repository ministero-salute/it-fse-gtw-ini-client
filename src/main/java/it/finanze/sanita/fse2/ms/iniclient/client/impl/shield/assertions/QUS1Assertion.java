package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * QUS1 - Do not understand stored query id
 * <p>
 * {@code AdhocQuery/@id} deve essere una delle stored query ammesse (FindDocuments, GetDocuments, FindDocumentsByReferenceId).
 */
@Component
public class QUS1Assertion extends AbstractShieldQueryAssertion {

    public QUS1Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(STORED_QUERIES.contains(queryId(document)));
    }
}
