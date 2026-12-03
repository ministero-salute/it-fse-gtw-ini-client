package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R109: imposta @value di SHIELD_SS_SOURCE_ID a '120'
 */
@Component
@RequiredArgsConstructor
public class R109Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_SS_SOURCE_ID, "value", "120");
        return cloned;
    }
}
