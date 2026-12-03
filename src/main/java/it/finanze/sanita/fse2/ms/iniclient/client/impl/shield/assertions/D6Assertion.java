package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * D6 - Wrong value of ObjectRef id: it must start with urn:uuid:
 * <p>
 * Ogni {@code id} valorizzato degli {@code ObjectRef} deve iniziare con {@code urn:uuid:}. Un id assente o vuoto è compito di D5.
 */
@Component
public class D6Assertion extends AbstractShieldDeleteAssertion {

    public D6Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateDelete(SOAPPart document) throws XPathExpressionException {
        NodeList refs = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS);
        for (int i = 0; refs != null && i < refs.getLength(); i++) {
            String id = ((Element) refs.item(i)).getAttribute("id").trim();
            if (ShieldChecks.present(id) && !id.startsWith("urn:uuid:")) {
                return ShieldChecks.result(false, Map.of("$OBJECTREF_ID$", id));
            }
        }
        return ShieldChecks.ok();
    }
}
