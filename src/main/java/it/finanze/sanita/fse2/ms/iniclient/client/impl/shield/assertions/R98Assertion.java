package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.List;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R98 - Missing SubmissionSet.contentType.
 * <p>
 * La Classification contentTypeCode ({@code classificationScheme=urn:uuid:aa543740-…}) deve essere figlia diretta del
 * RegistryPackage che rappresenta il SubmissionSet. Il SubmissionSet è il RegistryPackage indicato dal
 * {@code classifiedObject} della Classification {@code urn:uuid:a54d6aa5-…}; se quella Classification manca
 * (compito di R4/R5) si considerano tutti i RegistryPackage della richiesta.
 * Una Classification contentTypeCode posta altrove (es. nell'ExtrinsicObject o direttamente nella RegistryObjectList)
 * non conta.
 */
@Component
@RequiredArgsConstructor
public class R98Assertion extends AbstractShieldAssertion {

    static final String CONTENT_TYPE_CODE_SCHEME = "urn:uuid:aa543740-bdda-424e-8c96-df4873be8500";

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        List<Element> submissionSets = submissionSets(document);
        if (submissionSets.isEmpty()) {
            return ShieldChecks.result(false, null);
        }
        for (Element submissionSet : submissionSets) {
            if (!hasContentTypeCode(submissionSet)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }

    /** RegistryPackage del SubmissionSet. */
    private List<Element> submissionSets(SOAPPart document) throws XPathExpressionException {
        String submissionSetId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION_CLASSIFIED_OBJECT);
        NodeList packages = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGES);
        List<Element> all = new ArrayList<>();
        List<Element> classified = new ArrayList<>();
        for (int i = 0; packages != null && i < packages.getLength(); i++) {
            Element registryPackage = (Element) packages.item(i);
            all.add(registryPackage);
            if (ShieldChecks.present(submissionSetId) && submissionSetId.equals(registryPackage.getAttribute("id").trim())) {
                classified.add(registryPackage);
            }
        }
        return ShieldChecks.present(submissionSetId) ? classified : all;
    }

    /** {@code true} se il RegistryPackage ha come figlia diretta la Classification contentTypeCode. */
    private static boolean hasContentTypeCode(Element registryPackage) {
        for (Node child = registryPackage.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof Element element && "Classification".equals(element.getLocalName())
                    && CONTENT_TYPE_CODE_SCHEME.equals(element.getAttribute("classificationScheme").trim())) {
                return true;
            }
        }
        return false;
    }
}
