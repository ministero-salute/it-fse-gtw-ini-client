package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per Q13 (sulla query soap-query-request.xml): GetDocuments senza né $XDSDocumentEntryUniqueId né $XDSDocumentEntryEntryUUID.
 */
@Component
@RequiredArgsConstructor
public class Q13Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.remove(cloned, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_SLOTS);
        query.addSlot(cloned, "$XDSDocumentEntryType", "('urn:uuid:7edca82f-054d-47f2-a032-9b2a5b5186c1')");
        return cloned;
    }
}
