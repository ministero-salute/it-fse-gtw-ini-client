package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per Q19 (sulla query soap-query-request.xml): ObjectRef con un URN UUID che non è uno schema XDS.
 */
@Component
@RequiredArgsConstructor
public class Q19Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        query.addObjectRef(cloned, "urn:uuid:00000000-0000-0000-0000-000000000000");
        return cloned;
    }
}
