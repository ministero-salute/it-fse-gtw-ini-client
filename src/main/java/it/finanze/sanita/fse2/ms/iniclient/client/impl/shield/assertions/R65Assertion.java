package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R65 - Missing DocumentEntry.formatCode: la Classification deve esserci e avere il nodeRepresentation valorizzato.
 */
@Component
@RequiredArgsConstructor
public class R65Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_FORMAT_CODE_CLASSIFICATION);
        if (classifications == null || classifications.getLength() == 0) {
            return ShieldChecks.result(false);
        }
        String code = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_FORMAT_CODE_NODE_REPRESENTATION);
        return ShieldChecks.result(ShieldChecks.present(code));
    }
}
