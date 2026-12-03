package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT21: imposta hl7:type a {@code ('11111-1^^2.16.840.1.113883.6.1')}, formato corretto ma codice
 * LOINC non tra le tipologie documentali ammesse.
 */
@Component
@RequiredArgsConstructor
public class PIT21NotAllowedPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES, "('11111-1^^2.16.840.1.113883.6.1')");
        return cloned;
    }
}
