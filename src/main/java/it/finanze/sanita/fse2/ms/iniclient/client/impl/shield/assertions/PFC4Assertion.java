package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFC4 - Public key not found into the KeyInfo element: dal certificato del KeyInfo deve potersi ricavare la
 * chiave pubblica.
 */
@Component
@RequiredArgsConstructor
public class PFC4Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        org.w3c.dom.NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE);
        if (nodes == null || nodes.getLength() == 0) {
            // Elemento assente: è compito di PFC5.
            return ShieldChecks.ok();
        }
        String base64 = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE);
        if (!ShieldChecks.present(base64)) {
            return ShieldChecks.result(false, java.util.Map.of("$ERROR$", "X509Certificate is empty"));
        }
        java.security.cert.X509Certificate certificate = ShieldChecks.parseCertificate(base64);
        if (certificate == null) {
            // Contenuto non decodificabile: è compito di PFC6.
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(certificate.getPublicKey() != null,
                java.util.Map.of("$ERROR$", "no public key in certificate"));
    }
}
