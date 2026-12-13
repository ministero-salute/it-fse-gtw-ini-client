package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R38 - Mismatch between classifiedObject of DocumentEntry.eventCodeList and DocumentEntry.entryUUID
 * <p>
 * L'eventCodeList è facoltativa: la regola si attiva solo se il metadato è presente. Se la Classification
 * eventCodeList è assente la regola passa; se è presente si effettua il controllo.
 */
@Component
@RequiredArgsConstructor
public class R38Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // L'eventCodeList è facoltativa: se il metadato è assente la regola passa.
        if (xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).getLength() == 0) {
            return ShieldChecks.ok();
        }
        // Ogni classifiedObject deve essere valorizzato e uguale all'identificativo atteso.
        String expected = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_ID);
        // Un classifiedObject vuoto o assente è un errore: il riferimento all'oggetto non è valorizzato.
        org.w3c.dom.NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            String value = ((org.w3c.dom.Element) classifications.item(i)).getAttribute("classifiedObject").trim();
            if (!ShieldChecks.present(value) || !value.equals(expected)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
