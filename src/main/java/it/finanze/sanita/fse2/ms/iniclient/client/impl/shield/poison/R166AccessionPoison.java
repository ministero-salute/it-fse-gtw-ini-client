package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R166: numero di accesso con un OID fuori dal ramo 2.16.840.1.113883.2.9.2.[REGIONE].
 */
@Component
@RequiredArgsConstructor
public class R166AccessionPoison extends AbstractShieldPoison {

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
        value.setTextContent("126391^^^&2.16.840.1.113883.2.9.4.1.3.200308200408&ISO^urn:ihe:iti:xds:2013:accession");
        valueList.appendChild(value);
        slot.appendChild(valueList);
        extrinsicObject.insertBefore(slot, extrinsicObject.getFirstChild());
        return cloned;
    }
}
