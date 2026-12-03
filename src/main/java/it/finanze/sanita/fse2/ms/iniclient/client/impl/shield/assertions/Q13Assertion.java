package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q13 - Either $XDSDocumentEntryEntryUUID or $XDSDocumentEntryUniqueId parameters must be present
 * <p>
 * Per la GetDocuments deve essere presente e valorizzato almeno uno tra {@code $XDSDocumentEntryEntryUUID} e {@code $XDSDocumentEntryUniqueId}.
 */
@Component
public class Q13Assertion extends AbstractShieldQueryAssertion {

    public Q13Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        if (!GET_DOCUMENTS.equals(queryId(document))) {
            return ShieldChecks.ok();
        }
        Map<String, List<String>> slots = slots(document);
        return ShieldChecks.result(valued(slots.get("$XDSDocumentEntryEntryUUID")) || valued(slots.get("$XDSDocumentEntryUniqueId")));
    }
}
