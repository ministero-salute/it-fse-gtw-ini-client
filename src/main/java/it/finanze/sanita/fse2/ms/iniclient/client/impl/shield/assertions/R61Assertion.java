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
 * R61 - Missing classification scheme
 * <p>
 * Ogni Classification esterna della {@code SubmitObjectsRequest} (classCode, typeCode, author, contentTypeCode…, in
 * ExtrinsicObject e RegistryPackage) deve avere l'attributo {@code classificationScheme} valorizzato.
 * <p>
 * Le Classification interne, che si identificano con il {@code classificationNode} (SubmissionSet, limitedMetadata),
 * non hanno lo scheme e non vengono verificate: la Classification del SubmissionSet con uno scheme è compito di R6.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R61Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList classifications = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST_CLASSIFICATIONS);
        for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
            Element classification = (Element) classifications.item(i);
            if (ShieldChecks.present(classification.getAttribute("classificationNode"))) {
                continue; // Classification interna: si identifica con il classificationNode
            }
            if (!ShieldChecks.present(classification.getAttribute("classificationScheme"))) {
                log.warn("R61: classificationScheme assente per la Classification '{}'", classification.getAttribute("id"));
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
