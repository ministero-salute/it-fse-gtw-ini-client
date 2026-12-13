package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT52 - Wrong attribute value of urn:oasis:names:tc:xacml:2.0:subject:role
 * <p>
 * Stesso controllo di PIT35: ogni valore di {@code subject:role} deve appartenere ai ruoli ammessi
 * ({@link ShieldValueSets#ROLE_CODES}, come {@code RoleEnum}); un valore vuoto non è consentito.
 */
@Component
@RequiredArgsConstructor
public class PIT52Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_ROLE_VALUES)) {
            if (!ShieldValueSets.ROLE_CODES.contains(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
