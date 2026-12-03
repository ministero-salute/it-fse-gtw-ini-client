package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q6 - Wrong value of $XDSDocumentEntryStatus
 * <p>
 * Se presente, ogni valore di {@code $XDSDocumentEntryStatus} deve essere uno stato ebRIM ammesso (Approved, Deprecated, Submitted).
 */
@Component
public class Q6Assertion extends AbstractShieldQueryAssertion {

    public Q6Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryStatus");
        if (values == null) {
            return ShieldChecks.ok(); // parametro non presente nella query
        }
        List<String> items = allItems(values);
        if (items == null || items.isEmpty()) {
            return ShieldChecks.result(false);
        }
        for (String item : items) {
            if (!(STATUS.contains(item))) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
