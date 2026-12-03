package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per D1 (sulla cancellazione soap-delete-request.xml): rimuove la RemoveObjectsRequest dal body.
 */
@Component
@RequiredArgsConstructor
public class D1Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final DeletePoisonSupport delete;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.remove(cloned, EnvelopeXPathEnum.SHIELD_REMOVE_OBJECTS_REQUEST);
        return cloned;
    }
}
