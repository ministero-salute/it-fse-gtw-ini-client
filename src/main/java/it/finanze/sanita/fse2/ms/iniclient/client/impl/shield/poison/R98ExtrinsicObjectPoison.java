package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Node;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R98: sposta la Classification contentTypeCode dal RegistryPackage all'ExtrinsicObject (DocumentEntry).
 */
@Component
@RequiredArgsConstructor
public class R98ExtrinsicObjectPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Node classification = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_CONTENT_TYPE_CODE_CLASSIFICATION).item(0);
        Node extrinsicObject = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        classification.getParentNode().removeChild(classification);
        extrinsicObject.appendChild(classification);
        return cloned;
    }
}
