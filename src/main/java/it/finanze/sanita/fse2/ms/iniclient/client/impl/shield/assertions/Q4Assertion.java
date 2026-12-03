package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q4 - Wrong format value for $SLOTNAME$
 * <p>
 * Ogni valore valorizzato degli slot dell'AdhocQuery deve essere nella sintassi delle stored query: lista {@code ('a','b')}, stringa {@code 'a'} o numero. I valori vuoti sono compito di QMP2.
 */
@Component
public class Q4Assertion extends AbstractShieldQueryAssertion {

    public Q4Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        for (Map.Entry<String, List<String>> slot : slots(document).entrySet()) {
            for (String value : slot.getValue()) {
                if (ShieldChecks.present(value) && items(value) == null) {
                    return ShieldChecks.result(false, Map.of("$SLOTNAME$", slot.getKey()));
                }
            }
        }
        return ShieldChecks.ok();
    }
}
