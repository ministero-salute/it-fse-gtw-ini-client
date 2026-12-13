package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT11: imposta il NameFormat uri sull'Attribute {@code SubjectApplicationVersion}, che richiede basic.
 */
@Component
@RequiredArgsConstructor
public class PIT11SubjectApplicationVersionPoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_PIT2_SUBJECT_APPLICATION_VERSION_ATTRIBUTE, "NameFormat", "urn:oasis:names:tc:SAML:2.0:attrname-format:uri");
        return cloned;
    }
}
