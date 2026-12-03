package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * D2 - Missing ObjectRefList
 * <p>
 * La {@code RemoveObjectsRequest} deve contenere l'{@code ObjectRefList}. Se manca la RemoveObjectsRequest è compito di D1.
 */
@Component
public class D2Assertion extends AbstractShieldDeleteAssertion {

    public D2Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException {
        if (count(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECTS_REQUEST) == 0) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(count(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REF_LIST) > 0);
    }
}
