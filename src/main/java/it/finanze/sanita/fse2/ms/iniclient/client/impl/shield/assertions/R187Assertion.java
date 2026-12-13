package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R187 - Wrong value of the coding scheme of confidentialityCode: it is empty
 * <p>
 * Ogni Classification confidentialityCode deve avere lo slot {@code codingScheme} presente e valorizzato. Il valore (l'OID del
 * sistema di codifica) non viene verificato. Se la Classification è assente la regola passa: è compito di R64.
 */
@Component
@RequiredArgsConstructor
public class R187Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            if (!ShieldChecks.hasCodingScheme(classifications.item(i))) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
