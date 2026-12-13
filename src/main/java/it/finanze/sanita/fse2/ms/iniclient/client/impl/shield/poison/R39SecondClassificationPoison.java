package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R39: aggiunge un secondo atto clinico (Classification eventCodeList) con un objectType errato. Il primo
 * resta corretto, quindi la regola deve controllare tutte le Classification eventCodeList.
 */
@Component
@RequiredArgsConstructor
public class R39SecondClassificationPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element first = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).item(0);
        Element second = (Element) first.cloneNode(true);
        second.setAttribute("id", "IdEventCodeList_1");
        second.setAttribute("objectType", "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:ExternalIdentifier");
        first.getParentNode().insertBefore(second, first.getNextSibling());
        return cloned;
    }
}
