package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R227: P00 (de-oscuramento in alimentazione) su un documento non a maggior tutela (N).
 */
@Component
@RequiredArgsConstructor
public class R227DeOscuramentoPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION, "nodeRepresentation", "N");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_DISPLAY_NAME, "Normal");
        NodeList events = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = 0; i < events.getLength(); i++) {
            Element event = (Element) events.item(i);
            if ("P99".equals(event.getAttribute("nodeRepresentation"))) {
                event.setAttribute("nodeRepresentation", "P00");
                ((Element) event.getElementsByTagNameNS("*", "LocalizedString").item(0)).setAttribute("value", "De-Oscuramento in alimentazione");
            }
        }
        return cloned;
    }

    /** Toglie dall'eventCodeList l'atto clinico con il codice indicato. */
    static void removeEventCode(XPathUtility xPathUtility, SOAPPart document, String code) throws XPathExpressionException {
        NodeList events = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = events.getLength() - 1; i >= 0; i--) {
            Element event = (Element) events.item(i);
            if (code.equals(event.getAttribute("nodeRepresentation"))) {
                event.getParentNode().removeChild(event);
            }
        }
    }
}
