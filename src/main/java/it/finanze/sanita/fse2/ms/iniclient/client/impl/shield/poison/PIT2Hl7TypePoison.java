package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT2: rimuove l'attributo obbligatorio {@code urn:oasis:names:tc:xspa:1.0:resource:hl7:type} dall'asserzione di attributo.
 */
@Component
@RequiredArgsConstructor
public class PIT2Hl7TypePoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.remove(cloned, EnvelopeXPathEnum.SHIELD_PIT2_HL7_TYPE_ATTRIBUTE);
        return cloned;
    }
}
