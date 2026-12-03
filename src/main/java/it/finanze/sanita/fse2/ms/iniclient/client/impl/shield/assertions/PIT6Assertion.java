package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT6 - Conditions.NotBefore greater than Conditions.NotOnOrAfter in assertion.
 */
@Component
@RequiredArgsConstructor
public class PIT6Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.time.Instant notBefore = ShieldChecks.parseInstant(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_BEFORE));
        java.time.Instant notOnOrAfter = ShieldChecks.parseInstant(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_ON_OR_AFTER));
        // Si confrontano solo se ci sono entrambe e sono valide (il formato è controllato da PIT5).
        if (notBefore == null || notOnOrAfter == null) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(notBefore.isBefore(notOnOrAfter));
    }
}
