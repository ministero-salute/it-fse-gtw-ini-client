package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R166: riferimento order con un OID diverso da quello delle prescrizioni (4.3.8) e dei piani terapeutici (4.3.14).
 */
@Component
@RequiredArgsConstructor
public class R166OidPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        // La fixture non ha la referenceIdList: si aggiunge lo slot con un valore non conforme.
        Element extrinsicObject = (Element) xPathUtility.extractNodes(cloned, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT).item(0);
        String ns = extrinsicObject.getNamespaceURI();
        Element slot = cloned.createElementNS(ns, "Slot");
        slot.setAttribute("name", "urn:ihe:iti:xds:2013:referenceIdList");
        Element valueList = cloned.createElementNS(ns, "ValueList");
        Element value = cloned.createElementNS(ns, "Value");
        value.setTextContent("1200A4000000001^^^&2.16.840.1.113883.2.9.4.3.9&ISO^urn:ihe:iti:xds:2013:order");
        valueList.appendChild(value);
        slot.appendChild(valueList);
        extrinsicObject.insertBefore(slot, extrinsicObject.getFirstChild());
        return cloned;
    }
}
