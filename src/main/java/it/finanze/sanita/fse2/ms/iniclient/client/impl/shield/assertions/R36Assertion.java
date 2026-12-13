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
 * L'eventCodeList è facoltativa: la regola si attiva solo se il metadato è presente.
 * <ul>
 * <li>Classification eventCodeList assente: la regola passa.</li>
 * <li>Classification presente: il display name deve essere valorizzato e coincidere con la descrizione del codice
 * ({@link ShieldDisplayNames#EVENT_CODE}); altrimenti la regola fallisce.</li>
 * </ul>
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
        // L'eventCodeList è facoltativa: se il metadato è assente la regola passa.
        if (classifications == null || classifications.getLength() == 0) {
            return AssertionResultDto.builder()
                    .output(true)
                    .messageParameters(null)
                    .build();
        }
        // Metadato presente: si verifica il display name di ogni atto clinico.
        return AssertionResultDto.builder()
                .output(ShieldDisplayNames.isValid(classifications, ShieldDisplayNames.EVENT_CODE))
                .messageParameters(null)
                .build();
    }
}
