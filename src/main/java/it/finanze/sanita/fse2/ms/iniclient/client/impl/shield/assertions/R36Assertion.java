package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R36 - Wrong format data of display name for DocumentEntry.eventCodeList.
 * <p>
 * Il display name deve essere valorizzato e coincidere con la descrizione del codice
 * ({@link ShieldDisplayNames#EVENT_CODE}).
 */
@Component
@RequiredArgsConstructor
public class R36Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document)
            throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        // L'eventCodeList è facoltativa: se non ci sono atti clinici non c'è nulla da verificare.
        return AssertionResultDto.builder()
                .output(ShieldDisplayNames.isValid(classifications, ShieldDisplayNames.EVENT_CODE))
                .messageParameters(null)
                .build();
    }
}
