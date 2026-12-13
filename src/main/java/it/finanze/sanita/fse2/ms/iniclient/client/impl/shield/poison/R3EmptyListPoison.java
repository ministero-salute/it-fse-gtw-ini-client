package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Node;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R3: lascia la RegistryObjectList presente ma senza elementi (nessun ExtrinsicObject, RegistryPackage,
 * Classification o Association).
 */
@Component
@RequiredArgsConstructor
public class R3EmptyListPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        Node registryObjectList = xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_REGISTRY_OBJECT_LIST).item(0);
        while (registryObjectList.hasChildNodes()) {
            registryObjectList.removeChild(registryObjectList.getFirstChild());
        }
        return cloned;
    }
}
