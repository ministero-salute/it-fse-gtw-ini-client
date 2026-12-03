package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * PFC3 - Certificate within the SAML assertion not issued by a trusted CA: il certificato di firma deve essere
 * emesso da una delle CA del truststore indicato in {@code ini.client.shield.truststore.path}.
 * <p>Se la property non è valorizzata, la regola non può essere verificata e passa (con un warning nel log).
 */
@Slf4j
@Component
public class PFC3Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final java.util.List<java.security.cert.X509Certificate> trustedCas;

    public PFC3Assertion(XPathUtility xPathUtility,
            @Value("${ini.client.shield.truststore.path:}") String truststorePath,
            @Value("${ini.client.shield.truststore.password:}") String truststorePassword) {
        this.xPathUtility = xPathUtility;
        this.trustedCas = loadTrustedCas(truststorePath, truststorePassword);
    }

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        if (trustedCas.isEmpty()) {
            return ShieldChecks.ok();
        }
        java.security.cert.X509Certificate certificate = ShieldChecks.parseCertificate(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE));
        if (certificate == null) {
            // Certificato assente o illeggibile: è compito di PFC5/PFC6.
            return ShieldChecks.ok();
        }
        for (java.security.cert.X509Certificate ca : trustedCas) {
            // Certificato presente direttamente nel truststore.
            if (ca.equals(certificate)) {
                return ShieldChecks.ok();
            }
            if (ca.getSubjectX500Principal().equals(certificate.getIssuerX500Principal())) {
                try {
                    certificate.verify(ca.getPublicKey());
                    return ShieldChecks.ok();
                } catch (Exception ex) {
                    // firma del certificato non corrispondente a questa CA: si prova la successiva
                }
            }
        }
        return ShieldChecks.result(false, java.util.Map.of("$ERROR$",
                "issuer " + certificate.getIssuerX500Principal().getName() + " not trusted"));
    }

    private static java.util.List<java.security.cert.X509Certificate> loadTrustedCas(String path, String password) {
        java.util.List<java.security.cert.X509Certificate> out = new java.util.ArrayList<>();
        if (path == null || path.isBlank()) {
            log.warn("PFC3: ini.client.shield.truststore.path non configurato, la verifica della CA è disattivata");
            return out;
        }
        try (java.io.InputStream stream = it.finanze.sanita.fse2.ms.iniclient.utility.FileUtility
                .getFileFromAbsoluteOrResourceInputStream(path)) {
            java.security.KeyStore store = java.security.KeyStore.getInstance(path.toLowerCase().endsWith(".jks") ? "JKS" : "PKCS12");
            store.load(stream, password == null ? new char[0] : password.toCharArray());
            for (String alias : java.util.Collections.list(store.aliases())) {
                java.security.cert.Certificate certificate = store.getCertificate(alias);
                if (certificate instanceof java.security.cert.X509Certificate x509) {
                    out.add(x509);
                }
            }
        } catch (Exception ex) {
            throw new IllegalStateException("PFC3: impossibile caricare il truststore " + path, ex);
        }
        return out;
    }
}
