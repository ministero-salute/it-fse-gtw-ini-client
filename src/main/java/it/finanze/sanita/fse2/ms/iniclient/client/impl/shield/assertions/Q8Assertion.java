package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q8 - Wrong value of $XDSDocumentEntryCreationTimeTo
 * <p>
 * Se presente, {@code $XDSDocumentEntryCreationTimeTo} deve essere una data {@code YYYY[MM[DD[hh[mm[ss]]]]]} valida.
 */
@Component
public class Q8Assertion extends AbstractShieldQueryAssertion {

    public Q8Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryCreationTimeTo");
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
