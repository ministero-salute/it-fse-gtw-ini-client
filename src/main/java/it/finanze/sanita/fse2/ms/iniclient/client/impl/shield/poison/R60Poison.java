package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R60: imposta @nodeRepresentation di SHIELD_TYPE_CODE_CLASSIFICATION a '00000-0'
 */
@Component
@RequiredArgsConstructor
public class R60Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION, "nodeRepresentation", "00000-0");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES, "('00000-0^^2.16.840.1.113883.6.1')");
        return cloned;
    }
}
