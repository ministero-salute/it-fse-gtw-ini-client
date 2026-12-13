package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT10: rimuove l'attributo Name dall'Attribute {@code urn:oasis:names:tc:xspa:1.0:subject:organization-id}.
 */
@Component
@RequiredArgsConstructor
public class PIT10OrganizationIdPoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.removeAttribute(cloned, EnvelopeXPathEnum.SHIELD_PIT2_ORGANIZATION_ID_ATTRIBUTE, "Name");
        return cloned;
    }
}
