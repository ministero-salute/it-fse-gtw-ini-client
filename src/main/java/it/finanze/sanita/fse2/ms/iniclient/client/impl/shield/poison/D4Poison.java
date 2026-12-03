package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per D4 (sulla cancellazione soap-delete-request.xml): ObjectRefList senza ObjectRef.
 */
@Component
@RequiredArgsConstructor
public class D4Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final DeletePoisonSupport delete;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        delete.removeAll(cloned, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECT_REFS);
        return cloned;
    }
}
