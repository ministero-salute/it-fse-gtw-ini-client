package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT11: imposta @NameFormat di SHIELD_SAML_ATTRIBUTES a 'urn:oasis:names:tc:SAML:2.0:attrname-format:unspecified'
 */
@Component
@RequiredArgsConstructor
public class PIT11Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SAML_ATTRIBUTES, "NameFormat", "urn:oasis:names:tc:SAML:2.0:attrname-format:unspecified");
        return cloned;
    }
}
