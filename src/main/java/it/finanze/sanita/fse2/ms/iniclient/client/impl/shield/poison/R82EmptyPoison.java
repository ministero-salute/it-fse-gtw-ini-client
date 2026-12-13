package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R82: svuota l'identificationScheme dell'ExternalIdentifier XDSSubmissionSet.sourceId.
 * <p>
 * Si usa un ExternalIdentifier che nessuna regola precedente legge: senza scheme l'uniqueId del DocumentEntry
 * non sarebbe più trovato e scatterebbe prima R76.
 */
@Component
@RequiredArgsConstructor
public class R82EmptyPoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID, "identificationScheme", "");
        return cloned;
    }
}
