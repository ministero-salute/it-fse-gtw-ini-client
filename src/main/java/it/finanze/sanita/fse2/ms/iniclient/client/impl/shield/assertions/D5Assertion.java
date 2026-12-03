package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * D5 - Missing ObjectRef id
 * <p>
 * Ogni {@code ObjectRef} deve avere l'attributo {@code id} valorizzato.
 */
@Component
public class D5Assertion extends AbstractShieldDeleteAssertion {

    public D5Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException {
        NodeList refs = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS);
        for (int i = 0; refs != null && i < refs.getLength(); i++) {
            String id = ((Element) refs.item(i)).getAttribute("id").trim();
            if (!ShieldChecks.present(id)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
