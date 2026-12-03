package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R46 - Wrong format data of display name for DocumentEntry.healthcareFacilityCode.
 * <p>
 * Il display name deve essere valorizzato e coincidere con la descrizione del codice
 * ({@link ShieldDisplayNames#HEALTHCARE_FACILITY_CODE}).
 */
@Component
@RequiredArgsConstructor
public class R46Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document)
            throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.SHIELD_FACILITY_CODE_CLASSIFICATION);
        // La Classification è obbligatoria: senza, il display name non è valorizzato.
        if (classifications == null || classifications.getLength() == 0) {
            return AssertionResultDto.builder().output(false).messageParameters(null).build();
        }
        return AssertionResultDto.builder()
                .output(ShieldDisplayNames.isValid(classifications, ShieldDisplayNames.HEALTHCARE_FACILITY_CODE))
                .messageParameters(null)
                .build();
    }
}
