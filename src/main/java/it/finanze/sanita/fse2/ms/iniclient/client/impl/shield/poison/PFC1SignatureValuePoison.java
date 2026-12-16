package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PFC1: SignatureValue alterato, la firma non è verificabile con la chiave pubblica del KeyInfo.
 */
@Component
@RequiredArgsConstructor
public class PFC1SignatureValuePoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element signature = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SIGNATURE).item(0);
        // SignatureValue alterato: il digest resta corretto, ma la firma non corrisponde più alla chiave pubblica.
        Element value = (Element) signature.getElementsByTagNameNS("http://www.w3.org/2000/09/xmldsig#", "SignatureValue").item(0);
        String text = value.getTextContent().trim();
        value.setTextContent((text.charAt(0) == 'A' ? "B" : "A") + text.substring(1));
        return cloned;
    }
}
