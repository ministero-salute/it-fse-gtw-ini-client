package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R62 - Wrong classified object for DocumentEntry.limitedMetadata
 * <p>
 * DocumentEntry.limitedMetadata è una Classification interna, con {@code classificationNode}
 * {@code urn:uuid:ab9b591b-83ab-4d03-8f5d-f93b1fb92e85} (IHE ITI TF-3, 4.2.3.2.29). Se è presente, il suo
 * {@code classifiedObject} deve essere valorizzato e uguale all'{@code id} del ExtrinsicObject.
 * <p>
 * Il metadato è facoltativo: se è assente la regola passa.
 */
@Component
@RequiredArgsConstructor
public class R62Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se il limitedMetadata è assente non ci sono Classification da verificare e la regola passa.
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_LIMITED_METADATA_CLASSIFICATION);
        if (classifications == null || classifications.getLength() == 0) {
            return ShieldChecks.ok();
        }
        String expected = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_ID);
        for (int i = 0; i < classifications.getLength(); i++) {
            String value = ((Element) classifications.item(i)).getAttribute("classifiedObject").trim();
            if (!ShieldChecks.present(value) || !value.equals(expected)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
