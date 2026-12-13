package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R39 - Wrong object type of classification DocumentEntry.eventCodeList
 * <p>
 * Ogni Classification eventCodeList ({@code urn:uuid:2c6b8cb7-…}), una per atto clinico, deve avere l'objectType
 * valorizzato e uguale a {@code urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification}. Un
 * objectType assente o vuoto è un errore.
 * <p>
 * L'eventCodeList è facoltativa: se non ci sono atti clinici la regola passa.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R39Assertion extends AbstractShieldAssertion {

    static final String CLASSIFICATION_OBJECT_TYPE = "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification";

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // L'eventCodeList è facoltativa: se il metadato è assente non c'è nulla da verificare e la regola passa.
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            String objectType = ((Element) classifications.item(i)).getAttribute("objectType").trim();
            if (!CLASSIFICATION_OBJECT_TYPE.equals(objectType)) {
                log.warn("R39: objectType non valido per l'eventCodeList: '{}'", objectType);
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
