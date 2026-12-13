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
 * R6 - Wrong classification scheme value of the classification related to the association: $association_ID$.
 * <p>
 * La Classification del SubmissionSet ({@code classificationNode=urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd}) è una
 * classificazione interna ebRIM: è identificata dal {@code classificationNode} e non deve avere un
 * {@code classificationScheme}, che appartiene alle classificazioni esterne. Il valore del classificationNode è compito
 * di R4, il classifiedObject di R5/R7, l'objectType di R8.
 */
@Component
@RequiredArgsConstructor
public class R6Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            Element classification = (Element) classifications.item(i);
            if (classification.hasAttribute("classificationScheme")) {
                return ShieldChecks.result(false, Map.of("$association_ID$", classification.getAttribute("id")));
            }
        }
        return ShieldChecks.ok();
    }
}
