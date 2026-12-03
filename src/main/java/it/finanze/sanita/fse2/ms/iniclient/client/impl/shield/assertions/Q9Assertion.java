package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q9 - $XDSDocumentEntryCreationTimeFrom greater than $XDSDocumentEntryCreationTimeTo
 * <p>
 * Se sono presenti entrambe le date (valide), {@code CreationTimeFrom} non deve essere successiva a {@code CreationTimeTo}. Il formato è compito di Q7/Q8.
 */
@Component
public class Q9Assertion extends AbstractShieldQueryAssertion {

    public Q9Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        Map<String, List<String>> slots = slots(document);
        List<String> from = slots.get("$XDSDocumentEntryCreationTimeFrom");
        List<String> to = slots.get("$XDSDocumentEntryCreationTimeTo");
        if (from == null || to == null) {
            return ShieldChecks.ok();
        }
        List<String> fromItems = allItems(from);
        List<String> toItems = allItems(to);
        if (fromItems == null || toItems == null || fromItems.isEmpty() || toItems.isEmpty()) {
            return ShieldChecks.ok();
        }
        java.time.LocalDateTime fromDate = parseQueryDate(fromItems.get(0));
        java.time.LocalDateTime toDate = parseQueryDate(toItems.get(0));
        if (fromDate == null || toDate == null) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(!fromDate.isAfter(toDate));
    }
}
