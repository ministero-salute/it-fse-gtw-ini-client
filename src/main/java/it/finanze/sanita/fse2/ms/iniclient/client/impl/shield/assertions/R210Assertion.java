package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R210 - Wrong value of codeList: it is empty
 * <p>
 * Ogni Classification eventCodeList ({@code urn:uuid:2c6b8cb7-…}), una per atto clinico, deve avere il codice
 * ({@code nodeRepresentation}) presente e valorizzato. Il valore del codice è verificato da R40.
 * <p>
 * L'eventCodeList è facoltativa: se non ci sono atti clinici la regola passa.
 */
@Component
@RequiredArgsConstructor
public class R210Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se l'eventCodeList è assente non ci sono Classification da verificare e la regola passa.
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            if (!ShieldChecks.present(((Element) classifications.item(i)).getAttribute("nodeRepresentation"))) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
