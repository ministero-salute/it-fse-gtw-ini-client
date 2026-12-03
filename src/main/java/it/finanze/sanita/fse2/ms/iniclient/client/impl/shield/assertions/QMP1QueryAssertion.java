package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

/**
 * QMP1 - Missing ad-hoc query.
 * <p>
 * Applica {@link QMP1Assertion} (già presente) solo ai messaggi di query: sugli altri messaggi l'AdhocQuery non c'è
 * e la regola non deve scattare.
 */
@Component
public class QMP1QueryAssertion extends AbstractShieldQueryAssertion {

    private final QMP1Assertion qmp1Assertion;

    public QMP1QueryAssertion(XPathUtility xPathUtility, QMP1Assertion qmp1Assertion) {
        super(xPathUtility);
        this.qmp1Assertion = qmp1Assertion;
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        return qmp1Assertion.evaluate(document);
    }
}
