package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R82: rimuove l'identificationScheme dell'ExternalIdentifier XDSSubmissionSet.uniqueId.
 * <p>
 * Si usa un ExternalIdentifier che nessuna regola precedente legge: senza scheme il patientId o l'uniqueId del
 * DocumentEntry non sarebbero più trovati e scatterebbero prima PFA7 o R76.
 */
@Component
@RequiredArgsConstructor
public class R82Poison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.removeAttribute(cloned, EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID, "identificationScheme");
        return cloned;
    }
}
