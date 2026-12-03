package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per Q18 (sulla query soap-query-request.xml): $XDSDocumentEntryTypeCode diverso da hl7:type dell'asserzione.
 */
@Component
@RequiredArgsConstructor
public class Q18Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        query.addSlot(cloned, "$XDSDocumentEntryTypeCode", "('11502-2^^2.16.840.1.113883.6.1')");
        return cloned;
    }
}
