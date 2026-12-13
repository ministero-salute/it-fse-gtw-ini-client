package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R56 - Wrong format data of display name for DocumentEntry.typeCode.
 * <p>
 * Il display name deve essere valorizzato e coincidere, ignorando maiuscole e minuscole, con una delle descrizioni del
 * codice ({@link ShieldDisplayNames#TYPE_CODE}): il Display Name LOINC in inglese della Tabella 2.19-1 dell'affinity
 * domain oppure la descrizione in italiano (es. {@code 11488-4}: "Consult note" o "Nota di consulto").
 */
@Component
@RequiredArgsConstructor
public class R56Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document)
            throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION);
        // La Classification è obbligatoria: senza, il display name non è valorizzato.
        if (classifications == null || classifications.getLength() == 0) {
            return AssertionResultDto.builder().output(false).messageParameters(null).build();
        }
        return AssertionResultDto.builder()
                .output(ShieldDisplayNames.isValidIgnoreCase(classifications, ShieldDisplayNames.TYPE_CODE))
                .messageParameters(null)
                .build();
    }
}
