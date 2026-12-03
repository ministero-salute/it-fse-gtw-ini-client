package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q12 - Wrong value format of $XDSDocumentEntryTypeCode
 * <p>
 * Se presente, ogni valore di {@code $XDSDocumentEntryTypeCode} deve avere il formato {@code CODICE^^2.16.840.1.113883.6.1} con il codice tra le tipologie documentali ammesse.
 */
@Component
public class Q12Assertion extends AbstractShieldQueryAssertion {

    public Q12Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryTypeCode");
        if (values == null) {
            return ShieldChecks.ok(); // parametro non presente nella query
        }
        List<String> items = allItems(values);
        if (items == null || items.isEmpty()) {
            return ShieldChecks.result(false);
        }
        for (String item : items) {
            if (!(typeCode(item) != null)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
