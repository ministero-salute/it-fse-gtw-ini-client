package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PME1 - Assertion expired: l'istante attuale deve essere compreso tra NotBefore e NotOnOrAfter.
 */
@Component
@RequiredArgsConstructor
public class PME1Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.time.Instant now = clock.instant();
        java.time.Instant notBefore = ShieldChecks.parseInstant(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_BEFORE));
        java.time.Instant notOnOrAfter = ShieldChecks.parseInstant(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS_NOT_ON_OR_AFTER));
        // NotBefore viene impostato all'istante di creazione: si tollerano pochi secondi di differenza tra orologi.
        boolean started = notBefore == null || !now.plus(CLOCK_SKEW).isBefore(notBefore);
        boolean notExpired = notOnOrAfter == null || now.isBefore(notOnOrAfter);
        return ShieldChecks.result(started && notExpired);
    }

    private static final java.time.Duration CLOCK_SKEW = java.time.Duration.ofSeconds(60);

    /** Sostituibile nei test. */
    private java.time.Clock clock = java.time.Clock.systemUTC();

    void setClock(java.time.Clock clock) {
        this.clock = clock;
    }
}
