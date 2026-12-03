package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * QMP2 - Missing value for slot $SLOT_NAME$
 * <p>
 * Ogni Slot dell'AdhocQuery deve avere almeno un {@code ValueList/Value} e nessun valore vuoto.
 */
@Component
public class QMP2Assertion extends AbstractShieldQueryAssertion {

    public QMP2Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        for (Map.Entry<String, List<String>> slot : slots(document).entrySet()) {
            if (!valued(slot.getValue())) {
                return ShieldChecks.result(false, Map.of("$SLOT_NAME$", slot.getKey()));
            }
        }
        return ShieldChecks.ok();
    }
}
