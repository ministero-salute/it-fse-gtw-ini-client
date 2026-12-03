package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q7 - Wrong value of $XDSDocumentEntryCreationTimeFrom
 * <p>
 * Se presente, {@code $XDSDocumentEntryCreationTimeFrom} deve essere una data {@code YYYY[MM[DD[hh[mm[ss]]]]]} valida.
 */
@Component
public class Q7Assertion extends AbstractShieldQueryAssertion {

    public Q7Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryCreationTimeFrom");
        if (values == null) {
            return ShieldChecks.ok(); // parametro non presente nella query
        }
        List<String> items = allItems(values);
        if (items == null || items.isEmpty()) {
            return ShieldChecks.result(false);
        }
        for (String item : items) {
            if (!(parseQueryDate(item) != null)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
