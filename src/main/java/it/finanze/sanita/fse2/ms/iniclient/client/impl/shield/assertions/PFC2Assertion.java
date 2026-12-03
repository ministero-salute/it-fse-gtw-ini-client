package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFC2 - Certificate not valid: il certificato di firma deve essere nel suo periodo di validità.
 */
@Component
@RequiredArgsConstructor
public class PFC2Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    /** Sostituibile nei test. */
    private java.time.Clock clock = java.time.Clock.systemUTC();

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.security.cert.X509Certificate certificate = ShieldChecks.parseCertificate(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE));
        if (certificate == null) {
            // Certificato assente o illeggibile: è compito di PFC5/PFC6.
            return ShieldChecks.ok();
        }
        try {
            certificate.checkValidity(java.util.Date.from(clock.instant()));
            return ShieldChecks.ok();
        } catch (java.security.cert.CertificateExpiredException | java.security.cert.CertificateNotYetValidException ex) {
            return ShieldChecks.result(false, java.util.Map.of("$ERROR$", ex.getMessage()));
        }
    }

    void setClock(java.time.Clock clock) {
        this.clock = clock;
    }
}
