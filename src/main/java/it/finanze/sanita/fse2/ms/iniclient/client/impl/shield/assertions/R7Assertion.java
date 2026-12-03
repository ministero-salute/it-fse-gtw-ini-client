package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R7 - Wrong classified object value of the classification related to the association: $association_ID$.
 * <p>
 * Il {@code classifiedObject} della Classification del SubmissionSet ({@code classificationNode=urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd}) deve
 * coincidere con l'{@code id} del RegistryPackage. Se il classifiedObject manca la regola passa: l'assenza è
 * verificata da R5.
 */
@Component
@RequiredArgsConstructor
public class R7Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String registryPackageId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            Element classification = (Element) classifications.item(i);
            String classifiedObject = classification.getAttribute("classifiedObject");
            if (!ShieldChecks.present(classifiedObject)) {
                continue; // classifiedObject assente: è compito di R5
            }
            if (!classifiedObject.trim().equals(registryPackageId == null ? null : registryPackageId.trim())) {
                return ShieldChecks.result(false, Map.of("$association_ID$", classification.getAttribute("id")));
            }
        }
        return ShieldChecks.ok();
    }
}
