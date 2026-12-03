package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT24 - Wrong attribute value of $PURPOSEOFUSEURN$
 */
@Component
@RequiredArgsConstructor
public class PIT24Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Ogni valore presente deve appartenere al value set PURPOSE_OF_USE: un valore vuoto non è consentito.
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_PURPOSE_OF_USE_VALUES)) {
            if (!ShieldValueSets.PURPOSE_OF_USE_CODES.contains(value)) {
                return ShieldChecks.result(false, java.util.Map.of("$PURPOSEOFUSEURN$", "urn:oasis:names:tc:xspa:1.0:subject:purposeofuse"));
            }
        }
        return ShieldChecks.result(true, java.util.Map.of("$PURPOSEOFUSEURN$", "urn:oasis:names:tc:xspa:1.0:subject:purposeofuse"));
    }
}
