package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R88: SubmissionSet.author e RegistryPackage dichiarano home diversi.
 */
@Component
@RequiredArgsConstructor
public class R88DifferentPoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE, "home", "urn:oid:2.16.840.1.113883.2.9.2.120");
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION, "home", "urn:oid:2.16.840.1.113883.2.9.2.50");
        return cloned;
    }
}
