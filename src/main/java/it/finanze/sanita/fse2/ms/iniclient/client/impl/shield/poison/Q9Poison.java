package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per Q9 (sulla query soap-query-request.xml): $XDSDocumentEntryCreationTimeFrom successiva a $XDSDocumentEntryCreationTimeTo.
 */
@Component
@RequiredArgsConstructor
public class Q9Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        query.addSlot(cloned, "$XDSDocumentEntryCreationTimeFrom", "20241030");
        query.addSlot(cloned, "$XDSDocumentEntryCreationTimeTo", "20241029");
        return cloned;
    }
}
