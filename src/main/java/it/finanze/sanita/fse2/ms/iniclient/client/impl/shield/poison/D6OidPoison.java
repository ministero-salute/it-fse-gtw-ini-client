package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per D6 (sulla cancellazione soap-delete-request.xml): id dell'ObjectRef con prefisso urn:oid: al posto di urn:uuid:.
 */
@Component
@RequiredArgsConstructor
public class D6OidPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final DeletePoisonSupport delete;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        delete.setFirstObjectRefId(cloned, "urn:oid:2.16.840.1.113883.2.9.4.3.8");
        return cloned;
    }
}
