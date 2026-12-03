package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R82: sostituisce l'identificationScheme di XDSSubmissionSet.uniqueId con uno non XDS: lo scheme obbligatorio non è più presente.
 */
@Component
@RequiredArgsConstructor
public class R82WrongSchemePoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID, "identificationScheme", "urn:uuid:00000000-0000-0000-0000-000000000000");
        return cloned;
    }
}
