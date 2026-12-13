package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R8: svuota l'objectType (R8_ASSOCIATION_CLASSIFICATION_OBJECTTYPE).
 */
@Component
@RequiredArgsConstructor
public class R8EmptyPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.R8_ASSOCIATION_CLASSIFICATION_OBJECTTYPE, "");
        return cloned;
    }
}
