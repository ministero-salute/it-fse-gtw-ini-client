package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT61 - Invalid header type code value for Access in EmergencyPSS
 * <p>
 * Nell'accesso in emergenza ({@code purposeofuse} = {@code EMERGENCY}) il type code dell'asserzione di attributo
 * ({@code hl7:type}) deve essere limitato al Profilo Sanitario Sintetico: {@code ('60591-5^^2.16.840.1.113883.6.1')}.
 * Con un altro purposeofuse la regola passa. Formato e codice di hl7:type sono compito di PIT21, la presenza di PIT2.
 */
@Component
@RequiredArgsConstructor
public class PIT61Assertion extends AbstractShieldAssertion {

    static final String EMERGENCY = "EMERGENCY";

    static final String PSS_TYPE = "('60591-5^^2.16.840.1.113883.6.1')";

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // La regola riguarda solo l'accesso in emergenza.
        boolean emergency = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_PURPOSE_OF_USE_VALUES)
                .stream().anyMatch(EMERGENCY::equals);
        if (!emergency) {
            return ShieldChecks.ok();
        }
        // Ogni valore valorizzato di hl7:type deve essere quello del Profilo Sanitario Sintetico.
        NodeList types = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES);
        for (int i = 0; types != null && i < types.getLength(); i++) {
            String value = types.item(i).getTextContent();
            if (ShieldChecks.present(value) && !PSS_TYPE.equals(value.trim())) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
