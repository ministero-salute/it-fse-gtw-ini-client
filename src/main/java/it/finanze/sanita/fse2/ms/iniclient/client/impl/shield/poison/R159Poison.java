package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R159: entryUUID del DocumentEntry in formato UUID invece che simbolico.
 * <p>
 * Si aggiornano anche i riferimenti all'id ({@code classifiedObject}, {@code registryObject}, {@code targetObject}),
 * così scatta solo R159 e non le regole sui riferimenti (R22, R28, R154…).
 */
@Component
@RequiredArgsConstructor
public class R159Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element extrinsicObject = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        String oldId = extrinsicObject.getAttribute("id");
        String newId = "urn:uuid:10b545ea-725c-446d-9b95-8aeb444eddf3";
        extrinsicObject.setAttribute("id", newId);
        NodeList all = cloned.getElementsByTagNameNS("*", "*");
        for (int i = 0; i < all.getLength(); i++) {
            Element element = (Element) all.item(i);
            for (String attribute : new String[] {"classifiedObject", "registryObject", "sourceObject", "targetObject"}) {
                if (oldId.equals(element.getAttribute(attribute))) {
                    element.setAttribute(attribute, newId);
                }
            }
        }
        return cloned;
    }
}
