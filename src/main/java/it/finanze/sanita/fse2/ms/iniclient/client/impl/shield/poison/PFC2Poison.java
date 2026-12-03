package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PFC2: sostituisce il certificato di firma con uno autofirmato già scaduto.
 */
@Component
@RequiredArgsConstructor
public class PFC2Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        java.time.Instant now = java.time.Instant.now();
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE,
                PoisonCertificates.selfSigned("CN=Shield Poison Expired", now.minus(java.time.Duration.ofDays(30)),
                        now.minus(java.time.Duration.ofDays(1))));
        return cloned;
    }
}
