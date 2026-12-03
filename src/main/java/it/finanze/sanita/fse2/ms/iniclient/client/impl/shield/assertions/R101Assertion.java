package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R101 - Mismatch between classifiedObject of SubmissionSet.patientId and SubmissionSet.entryUUID.
 * <p>
 * Il {@code registryObject} dell'ExternalIdentifier SubmissionSet.patientId (l'equivalente del classifiedObject di una
 * Classification) deve coincidere con l'{@code id} del RegistryPackage. Un registryObject assente o vuoto è un errore.
 * Se l'ExternalIdentifier manca la regola passa: l'assenza è verificata dalla regola di presenza.
 */
@Component
@RequiredArgsConstructor
public class R101Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String ownerId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        NodeList identifiers = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID);
        for (int i = 0; identifiers != null && i < identifiers.getLength(); i++) {
            String registryObject = ((Element) identifiers.item(i)).getAttribute("registryObject");
            if (!ShieldChecks.present(registryObject) || !registryObject.trim().equals(ownerId)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
