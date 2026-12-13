package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.ShieldXPathSupport;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R80: uniqueId con il ramo del repository (.4.5) invece di quello dei documenti (.4.4).
 */
@Component
@RequiredArgsConstructor
public class R80BranchPoison extends AbstractShieldPoison {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        shieldXPath.setAttribute(cloned, EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID, "value", "2.16.840.1.113883.2.9.2.120.4.5^DOC-20261023-000001");
        return cloned;
    }
}
