package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per D6 (sulla cancellazione soap-delete-request.xml): id dell'ObjectRef senza il prefisso urn:uuid:.
 */
@Component
@RequiredArgsConstructor
public class D6Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final DeletePoisonSupport delete;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        delete.setFirstObjectRefId(cloned, "3b6f2a9e-1c4d-4f7a-9e2b-8d5c6a1f0e42");
        return cloned;
    }
}
