package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * D4 - ObjectRefList is empty
 * <p>
 * L'{@code ObjectRefList} deve contenere almeno un {@code ObjectRef}. Se manca l'ObjectRefList è compito di D2.
 */
@Component
public class D4Assertion extends AbstractShieldDeleteAssertion {

    public D4Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException {
        if (count(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REF_LIST) == 0) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(count(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS) > 0);
    }
}
