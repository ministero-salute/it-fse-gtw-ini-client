package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PFC3: sostituisce il certificato di firma con uno valido ma emesso da una CA sconosciuta.
 */
@Component
@RequiredArgsConstructor
public class PFC3Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        java.time.Instant now = java.time.Instant.now();
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE,
                PoisonCertificates.selfSigned("CN=Shield Poison Untrusted CA", now.minus(java.time.Duration.ofDays(1)),
                        now.plus(java.time.Duration.ofDays(365))));
        return cloned;
    }
}
