package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R61: rimuove il classificationScheme della Classification eventCodeList del DocumentEntry. Si usa
 * l'eventCodeList perché è facoltativa: senza scheme le regole che la riconoscono dallo scheme la considerano assente e
 * passano, quindi scatta solo R61.
 */
@Component
@RequiredArgsConstructor
public class R61Poison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.removeAttribute(cloned, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION, "classificationScheme");
        return cloned;
    }
}
