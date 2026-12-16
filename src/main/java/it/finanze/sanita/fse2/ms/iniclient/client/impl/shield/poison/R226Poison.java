package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R226: erogato farmaceutico (60593-1) di SistemaTS senza referenceIdList.
 * <p>
 * Si allineano anche display name, classCode ({@code PRE}) e {@code hl7:type} dell'header, così il documento resta
 * coerente e scatta solo R226; dopo la modifica dell'header l'asserzione viene rifirmata.
 */
@Component
@RequiredArgsConstructor
public class R226Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_FACILITY_CODE_CLASSIFICATION, "nodeRepresentation", "SistemaTS");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_FACILITY_CODE_DISPLAY_NAME, "SistemaTS");
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_TYPE_CODE_CLASSIFICATION, "nodeRepresentation", "60593-1");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_TYPE_CODE_DISPLAY_NAME, "Erogazione farmaceutica");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES, "('60593-1^^2.16.840.1.113883.6.1')");
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_CLASS_CODE_CLASSIFICATION, "nodeRepresentation", "PRE");
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_CLASS_CODE_DISPLAY_NAME, "Prestazioni");
        // hl7:type è nell'asserzione firmata: si rifirma, così scatta R226 e non PFC1.
        return cloned;
    }
}
