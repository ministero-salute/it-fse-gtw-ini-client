package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * D1 - Missing body
 * <p>
 * Il body della cancellazione deve contenere la {@code RemoveObjectsRequest}.
 */
@Component
public class D1Assertion extends AbstractShieldDeleteAssertion {

    public D1Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(count(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECTS_REQUEST) > 0);
    }
}
