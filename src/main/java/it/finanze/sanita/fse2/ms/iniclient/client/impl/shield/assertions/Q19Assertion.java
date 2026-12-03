package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q19 - Mismatch between URN UUID of ObjectRef and URN UUID of classification schemes or identification schemes
 * <p>
 * Ogni {@code ObjectRef} dell'AdhocQueryRequest deve avere un {@code id} {@code urn:uuid:} che corrisponda a uno schema di classificazione o identificazione XDS noto. Se non ci sono ObjectRef la regola passa.
 */
@Component
public class Q19Assertion extends AbstractShieldQueryAssertion {

    public Q19Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList refs = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_OBJECT_REFS);
        for (int i = 0; refs != null && i < refs.getLength(); i++) {
            String id = ((org.w3c.dom.Element) refs.item(i)).getAttribute("id");
            if (!KNOWN_SCHEMES.contains(id.trim())) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
