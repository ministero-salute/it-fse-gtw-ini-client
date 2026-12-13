package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R97 - Wrong classified object for SubmissionSet.limitedMetadata
 * <p>
 * SubmissionSet.limitedMetadata è una Classification interna del RegistryPackage, con {@code classificationNode}
 * {@code urn:uuid:5003a9db-8d8d-49e6-bf0c-990e34ac7707} (IHE ITI TF-3, 4.2.3.3.13). Se è presente, il suo
 * {@code classifiedObject} deve essere valorizzato e uguale all'{@code id} del RegistryPackage. È la stessa regola di
 * R62 per il DocumentEntry.
 * <p>
 * Il metadato è facoltativo: se è assente la regola passa.
 */
@Component
@RequiredArgsConstructor
public class R97Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Se il limitedMetadata è assente non ci sono Classification da verificare e la regola passa.
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_LIMITED_METADATA_CLASSIFICATION);
        if (classifications == null || classifications.getLength() == 0) {
            return ShieldChecks.ok();
        }
        String expected = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        for (int i = 0; i < classifications.getLength(); i++) {
            String value = ((Element) classifications.item(i)).getAttribute("classifiedObject").trim();
            if (!ShieldChecks.present(value) || !value.equals(expected)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
