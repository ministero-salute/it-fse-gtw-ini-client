package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * PIT2 - Missing mandatory attributes in the attribute assertion.
 * <p>
 * Verifica che l'asserzione di attributo contenga gli attributi obbligatori della Tabella 7-1 dell'affinity domain.
 * Un attributo è considerato presente se ha almeno un {@code AttributeValue} valorizzato.
 * <ul>
 * <li>Sempre obbligatori: {@code subject:role}, {@code subject:purposeofuse}, {@code subject:organization-id},
 * {@code resource:resource-id}, {@code action:action-id}, {@code SubjectApplicationId},
 * {@code SubjectApplicationVendor}, {@code SubjectApplicationVersion}.</li>
 * <li>{@code subject:subject-id}: obbligatorio, tranne per le ricerche del Gateway
 * ({@code SubjectAuthenticator=GTW_950} con {@code action-id=READ}).</li>
 * <li>{@code environment:locality}: obbligatorio se l'utente non è assistito, tutore, genitore o delegato volontario
 * (ruoli ASS, TUT, GEN, ING).</li>
 * <li>{@code resource:patient:consent}: obbligatorio se l'utente non è assistito, tutore o genitore
 * (ruoli ASS, TUT, GEN).</li>
 * <li>{@code resource:hl7:type}: obbligatorio nella comunicazione dei metadati (body con {@code SubmitObjectsRequest}).</li>
 * </ul>
 * Non vengono verificati gli attributi del solo trasferimento indice ({@code TotalDocumentEntries},
 * {@code CurrentDocumentEntries}, {@code IndexTransferId}), {@code subject:organization} (non obbligatorio) e
 * {@code EmergencyReason} (il gateway non effettua accessi in emergenza).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PIT2Assertion extends AbstractShieldAssertion {

    static final String ROLE = "urn:oasis:names:tc:xacml:2.0:subject:role";
    static final String SUBJECT_ID = "urn:oasis:names:tc:xacml:1.0:subject:subject-id";
    static final String LOCALITY = "urn:oasis:names:tc:xspa:1.0:environment:locality";
    static final String PURPOSE_OF_USE = "urn:oasis:names:tc:xspa:1.0:subject:purposeofuse";
    static final String HL7_TYPE = "urn:oasis:names:tc:xspa:1.0:resource:hl7:type";
    static final String ORGANIZATION_ID = "urn:oasis:names:tc:xspa:1.0:subject:organization-id";
    static final String RESOURCE_ID = "urn:oasis:names:tc:xacml:1.0:resource:resource-id";
    static final String CONSENT = "urn:oasis:names:tc:xspa:1.0:resource:patient:consent";
    static final String ACTION_ID = "urn:oasis:names:tc:xacml:1.0:action:action-id";
    static final String SUBJECT_APPLICATION_ID = "SubjectApplicationId";
    static final String SUBJECT_APPLICATION_VENDOR = "SubjectApplicationVendor";
    static final String SUBJECT_APPLICATION_VERSION = "SubjectApplicationVersion";
    static final String SUBJECT_AUTHENTICATOR = "SubjectAuthenticator";

    /** Attributi obbligatori in ogni richiesta. */
    private static final List<String> ALWAYS_MANDATORY = List.of(
            ROLE,
            PURPOSE_OF_USE,
            ORGANIZATION_ID,
            RESOURCE_ID,
            ACTION_ID,
            SUBJECT_APPLICATION_ID,
            SUBJECT_APPLICATION_VENDOR,
            SUBJECT_APPLICATION_VERSION);

    /** Ruoli per cui la locality non è obbligatoria: assistito, tutore, genitore, delegato volontario. */
    private static final Set<String> ROLES_WITHOUT_LOCALITY = Set.of("ASS", "TUT", "GEN", "ING");

    /** Ruoli per cui il consenso non è obbligatorio: assistito, tutore, genitore. */
    private static final Set<String> ROLES_WITHOUT_CONSENT = Set.of("ASS", "TUT", "GEN");

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        Map<String, List<String>> attributes = readAttributes(document);

        List<String> mandatory = new ArrayList<>(ALWAYS_MANDATORY);

        String role = first(attributes, ROLE);
        if (role != null && !ROLES_WITHOUT_LOCALITY.contains(role)) {
            mandatory.add(LOCALITY);
        }
        if (role != null && !ROLES_WITHOUT_CONSENT.contains(role)) {
            mandatory.add(CONSENT);
        }

        boolean gatewayRead = Constants.IniClientConstants.SUBJECT_AUTHENTICATOR.equals(first(attributes, SUBJECT_AUTHENTICATOR))
                && Constants.IniClientConstants.READ_ACTION.equals(first(attributes, ACTION_ID));
        if (!gatewayRead) {
            mandatory.add(SUBJECT_ID);
        }

        NodeList submit = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST);
        if (submit != null && submit.getLength() > 0) {
            mandatory.add(HL7_TYPE);
        }

        for (String name : mandatory) {
            if (first(attributes, name) == null) {
                log.warn("PIT2: attributo obbligatorio mancante o non valorizzato: {}", name);
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }

    /**
     * Nome attributo -> valori valorizzati (trimmati) di tutti gli Attribute dell'AttributeStatement.
     */
    private Map<String, List<String>> readAttributes(SOAPPart document) throws XPathExpressionException {
        Map<String, List<String>> out = new HashMap<>();
        NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_ATTRIBUTES);
        for (int i = 0; nodes != null && i < nodes.getLength(); i++) {
            Element attribute = (Element) nodes.item(i);
            List<String> values = out.computeIfAbsent(attribute.getAttribute("Name").trim(), k -> new ArrayList<>());
            for (Node child = attribute.getFirstChild(); child != null; child = child.getNextSibling()) {
                if (child instanceof Element value && "AttributeValue".equals(value.getLocalName())
                        && ShieldChecks.present(value.getTextContent())) {
                    values.add(value.getTextContent().trim());
                }
            }
        }
        return out;
    }

    /** Primo valore valorizzato dell'attributo, {@code null} se l'attributo manca o non è valorizzato. */
    private static String first(Map<String, List<String>> attributes, String name) {
        List<String> values = attributes.get(name);
        return values == null || values.isEmpty() ? null : values.get(0);
    }
}
