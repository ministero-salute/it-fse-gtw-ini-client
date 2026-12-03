package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q10 - Missing slot list
 * <p>
 * L'AdhocQuery deve contenere almeno uno Slot con i parametri di ricerca.
 */
@Component
public class Q10Assertion extends AbstractShieldQueryAssertion {

    public Q10Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_SLOTS).getLength() > 0);
    }
}
