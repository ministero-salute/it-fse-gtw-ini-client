package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Node;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R204: rimuove lo slot codingScheme della Classification contentTypeCode.
 */
@Component
@RequiredArgsConstructor
public class R204MissingPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        // Value -> ValueList -> Slot codingScheme
        Node slot = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.CONTENTTYPE_CODING_SCHEME).item(0).getParentNode().getParentNode();
        slot.getParentNode().removeChild(slot);
        return cloned;
    }
}
