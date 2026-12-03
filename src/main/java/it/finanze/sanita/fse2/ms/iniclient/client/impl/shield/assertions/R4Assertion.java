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
 * R4 - Do not understand the classification of the RegistryPackage.
 * <p>
 * La classificazione del RegistryPackage è la Classification con {@code classificationNode} figlia diretta di
 * {@code RegistryObjectList} (fuori dal RegistryPackage). Deve essercene almeno una e tutte devono classificare il
 * RegistryPackage come SubmissionSet ({@code classificationNode=urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd}).
 */
@Component
@RequiredArgsConstructor
public class R4Assertion extends AbstractShieldAssertion {

    static final String SUBMISSION_SET_NODE = "urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd";

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REGISTRY_OBJECT_LIST_NODE_CLASSIFICATIONS);
        if (classifications == null || classifications.getLength() == 0) {
            return ShieldChecks.result(false);
        }
        for (int i = 0; i < classifications.getLength(); i++) {
            Element classification = (Element) classifications.item(i);
            if (!SUBMISSION_SET_NODE.equals(classification.getAttribute("classificationNode").trim())) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
