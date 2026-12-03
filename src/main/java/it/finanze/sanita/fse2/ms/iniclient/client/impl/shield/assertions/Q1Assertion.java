package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q1 - Missing body
 * <p>
 * Il body della query deve contenere l'{@code AdhocQueryRequest}.
 */
@Component
public class Q1Assertion extends AbstractShieldQueryAssertion {

    public Q1Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_REQUEST).getLength() > 0);
    }
}
