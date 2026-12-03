package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R211: imposta @value di LocalizedString sotto SHIELD_DE_UNIQUE_ID_NAME a 'XDSDocumentEntry.uniqueIdX'
 */
@Component
@RequiredArgsConstructor
public class R211Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setChildAttribute(cloned, EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID_NAME, "LocalizedString", "value", "XDSDocumentEntry.uniqueIdX");
        return cloned;
    }
}
