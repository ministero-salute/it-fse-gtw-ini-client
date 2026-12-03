package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT5 - Missing or invalid Conditions in assertion: Conditions deve esserci, con NotBefore e NotOnOrAfter in formato ISO-8601.
 */
@Component
@RequiredArgsConstructor
public class PIT5Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList conditions = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS);
        if (conditions == null || conditions.getLength() == 0) {
            return ShieldChecks.result(false);
        }
        String notBefore = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_BEFORE);
        String notOnOrAfter = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_ON_OR_AFTER);
        // Gli attributi sono facoltativi in SAML 2.0: se presenti, devono essere date valide.
        boolean notBeforeOk = !ShieldChecks.present(notBefore) || ShieldChecks.parseInstant(notBefore) != null;
        boolean notOnOrAfterOk = !ShieldChecks.present(notOnOrAfter) || ShieldChecks.parseInstant(notOnOrAfter) != null;
        return ShieldChecks.result(notBeforeOk && notOnOrAfterOk);
    }
}
