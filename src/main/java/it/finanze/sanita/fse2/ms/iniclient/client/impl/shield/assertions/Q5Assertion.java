package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q5 - Wrong value of $XDSDocumentEntryPatientId
 * <p>
 * Se presente, {@code $XDSDocumentEntryPatientId} deve contenere un codice fiscale con l'OID del MEF ({@code CF^^^&2.16.840.1.113883.2.9.4.3.2&ISO}).
 */
@Component
public class Q5Assertion extends AbstractShieldQueryAssertion {

    public Q5Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryPatientId");
        if (values == null) {
            return ShieldChecks.ok(); // parametro non presente nella query
        }
        List<String> items = allItems(values);
        if (items == null || items.isEmpty()) {
            return ShieldChecks.result(false);
        }
        for (String item : items) {
            if (!(ShieldChecks.matches(ShieldChecks.PATIENT_ID, item))) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
