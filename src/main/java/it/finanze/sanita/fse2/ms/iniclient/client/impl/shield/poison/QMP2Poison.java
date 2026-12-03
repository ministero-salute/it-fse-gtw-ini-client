package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per QMP2 (sulla query soap-query-request.xml): svuota il valore del primo slot.
 */
@Component
@RequiredArgsConstructor
public class QMP2Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final QueryPoisonSupport query;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_FIRST_SLOT_VALUE, "");
        return cloned;
    }
}
