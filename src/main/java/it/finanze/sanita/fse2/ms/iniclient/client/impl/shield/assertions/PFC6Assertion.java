package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFC6 - Wrong format of the certificate: il contenuto di X509Certificate deve essere un certificato X.509
 * codificato in Base64.
 */
@Component
@RequiredArgsConstructor
public class PFC6Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String base64 = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE);
        if (!ShieldChecks.present(base64)) {
            // Elemento assente o vuoto: è compito di PFC5/PFC4.
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(ShieldChecks.parseCertificate(base64) != null,
                java.util.Map.of("$ERROR$", "X509Certificate is not a valid Base64 DER certificate"));
    }
}
