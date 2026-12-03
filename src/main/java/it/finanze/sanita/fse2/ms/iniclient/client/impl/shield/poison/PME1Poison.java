package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PME1: imposta @NotOnOrAfter di SHIELD_SAML_CONDITIONS a '2000-01-01T00:00:00.000Z'
 */
@Component
@RequiredArgsConstructor
public class PME1Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS, "NotBefore", "1999-01-01T00:00:00.000Z");
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SAML_CONDITIONS, "NotOnOrAfter", "2000-01-01T00:00:00.000Z");
        return cloned;
    }
}
