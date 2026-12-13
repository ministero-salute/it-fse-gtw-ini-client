package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per PIT61: accesso in emergenza con type code di un referto di laboratorio (11502-2), nell'header e nel body, invece del Profilo Sanitario Sintetico.
 */
@Component
@RequiredArgsConstructor
public class PIT61LaboratoryPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SAML_PURPOSE_OF_USE_VALUES, "EMERGENCY");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES, "('11502-2^^2.16.840.1.113883.6.1')");
        // Allinea anche il typeCode del body, così header e body restano coerenti (PIT51) e scatta solo PIT61.
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION, "nodeRepresentation", "11502-2");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.R56_TYPECODE_DISPLAY_NAME, "Referto di Laboratorio");
        return cloned;
    }
}
