package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PFC1: l'asserzione viene modificata dopo la firma (IssueInstant), quindi il digest non corrisponde.
 */
@Component
@RequiredArgsConstructor
public class PFC1Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Element signature = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_SIGNATURE).item(0);
        // Modifica dopo la firma: l'IssueInstant dell'asserzione resta valido ma il digest non corrisponde più.
        Element assertion = (Element) signature.getParentNode();
        assertion.setAttribute("IssueInstant", assertion.getAttribute("IssueInstant").replaceFirst("\\.\\d+Z$", ".001Z"));
        return cloned;
    }
}
