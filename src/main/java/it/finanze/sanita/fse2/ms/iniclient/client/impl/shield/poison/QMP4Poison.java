package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per QMP4 (sulla query soap-query-request.xml): FindDocuments senza $XDSDocumentEntryStatus.
 */
@Component
@RequiredArgsConstructor
public class QMP4Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.remove(cloned, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_SLOTS);
        query.setQueryId(cloned, "urn:uuid:14d4debf-8f97-4251-9a74-a90016b0af0d");
        query.addSlot(cloned, "$XDSDocumentEntryPatientId", "('RSSCNZ92S19L259C^^^&2.16.840.1.113883.2.9.4.3.2&ISO')");
        return cloned;
    }
}
