package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * R82 - Missing identification scheme.
 * <p>
 * Ogni {@code ExternalIdentifier} della {@code SubmitObjectsRequest} deve avere {@code identificationScheme}
 * valorizzato, e devono essere presenti gli identificationScheme obbligatori di DocumentEntry e SubmissionSet:
 * <ul>
 * <li>{@code urn:uuid:58a6f841-…} XDSDocumentEntry.patientId</li>
 * <li>{@code urn:uuid:2e82c1f6-…} XDSDocumentEntry.uniqueId</li>
 * <li>{@code urn:uuid:6b5aea1a-…} XDSSubmissionSet.patientId</li>
 * <li>{@code urn:uuid:554ac39e-…} XDSSubmissionSet.sourceId</li>
 * <li>{@code urn:uuid:96fdda7c-…} XDSSubmissionSet.uniqueId</li>
 * </ul>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class R82Assertion extends AbstractShieldAssertion {

    static final List<String> MANDATORY_SCHEMES = List.of(
            "urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427",
            "urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab",
            "urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446",
            "urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832",
            "urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8");

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList identifiers = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST_EXTERNAL_IDENTIFIERS);
        Set<String> schemes = new HashSet<>();
        for (int i = 0; identifiers != null && i < identifiers.getLength(); i++) {
            Element identifier = (Element) identifiers.item(i);
            String scheme = identifier.getAttribute("identificationScheme");
            if (!ShieldChecks.present(scheme)) {
                log.warn("R82: identificationScheme assente per l'ExternalIdentifier {}", identifier.getAttribute("id"));
                return ShieldChecks.result(false);
            }
            schemes.add(scheme.trim());
        }
        for (String scheme : MANDATORY_SCHEMES) {
            if (!schemes.contains(scheme)) {
                log.warn("R82: identificationScheme obbligatorio mancante: {}", scheme);
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
