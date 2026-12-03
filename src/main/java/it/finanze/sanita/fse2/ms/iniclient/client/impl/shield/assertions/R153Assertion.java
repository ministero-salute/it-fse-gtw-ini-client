package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R153 - Missing association with SubmissionSet
 */
@Component
@RequiredArgsConstructor
public class R153Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Deve esistere almeno un elemento che punta all'identificativo atteso.
        String expected = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        return ShieldChecks.result(ShieldChecks.present(expected)
                && shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION_SOURCE_OBJECT).contains(expected), null);
    }
}
