package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Certificati X.509 autofirmati usati dai poison PFC2 e PFC3.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
final class PoisonCertificates {

    /**
     * Certificato autofirmato RSA 2048 in Base64, con il periodo di validità indicato.
     */
    static String selfSigned(String subject, java.time.Instant notBefore, java.time.Instant notAfter) {
        try {
            java.security.KeyPairGenerator generator = java.security.KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            java.security.KeyPair keys = generator.generateKeyPair();
            org.bouncycastle.asn1.x500.X500Name name = new org.bouncycastle.asn1.x500.X500Name(subject);
            org.bouncycastle.cert.X509v3CertificateBuilder builder = new org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder(
                    name, java.math.BigInteger.valueOf(System.nanoTime()), java.util.Date.from(notBefore),
                    java.util.Date.from(notAfter), name, keys.getPublic());
            org.bouncycastle.operator.ContentSigner signer = new org.bouncycastle.operator.jcajce.JcaContentSignerBuilder("SHA256withRSA")
                    .build(keys.getPrivate());
            byte[] der = builder.build(signer).getEncoded();
            return java.util.Base64.getEncoder().encodeToString(der);
        } catch (Exception ex) {
            throw new IllegalStateException("Impossibile generare il certificato di test", ex);
        }
    }
}
