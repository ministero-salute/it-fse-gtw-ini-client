package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R13 - Missing slot name.
 * <p>
 * Ogni {@code Slot} della {@code SubmitObjectsRequest} (ExtrinsicObject, RegistryPackage, Classification,
 * Association) deve avere l'attributo {@code name} valorizzato.
 */
@Component
@RequiredArgsConstructor
public class R13Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST_SLOTS);
        for (int i = 0; slots != null && i < slots.getLength(); i++) {
            Element slot = (Element) slots.item(i);
            if (!ShieldChecks.present(slot.getAttribute("name"))) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
