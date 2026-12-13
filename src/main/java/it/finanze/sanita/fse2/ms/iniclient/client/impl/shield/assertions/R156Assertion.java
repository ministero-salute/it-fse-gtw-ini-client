package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R156 - Wrong value of title: it is empty
 * <p>
 * Il titolo del documento (DocumentEntry.title) è il {@code Name} figlio diretto dell'ExtrinsicObject. Il metadato è
 * facoltativo: se il {@code Name} è assente la regola passa. Se è presente deve avere almeno un {@code LocalizedString}
 * e ognuno deve avere l'attributo {@code value} valorizzato.
 * <p>
 * Non riguarda il {@code Name} delle Classification e degli ExternalIdentifier (display name), che hanno regole
 * dedicate.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R156Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList extrinsicObjects = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT);
        for (int i = 0; extrinsicObjects != null && i < extrinsicObjects.getLength(); i++) {
            Element extrinsicObject = (Element) extrinsicObjects.item(i);
            for (Node child = extrinsicObject.getFirstChild(); child != null; child = child.getNextSibling()) {
                if (child instanceof Element name && "Name".equals(name.getLocalName()) && !hasTitle(name)) {
                    log.warn("R156: titolo vuoto nel DocumentEntry '{}'", extrinsicObject.getAttribute("id"));
                    return ShieldChecks.result(false, null);
                }
            }
        }
        return ShieldChecks.ok();
    }

    /** {@code true} se il Name ha almeno un LocalizedString e ognuno ha il value valorizzato. */
    private static boolean hasTitle(Element name) {
        NodeList strings = name.getElementsByTagNameNS("*", "LocalizedString");
        if (strings.getLength() == 0) {
            return false;
        }
        for (int i = 0; i < strings.getLength(); i++) {
            if (!ShieldChecks.present(((Element) strings.item(i)).getAttribute("value"))) {
                return false;
            }
        }
        return true;
    }
}
