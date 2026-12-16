package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;
import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R14 - Missing value for slot $SLOT_NAME$
 * <p>
 * Ogni Slot della {@code SubmitObjectsRequest} deve avere almeno un {@code Value} valorizzato. Sono esclusi gli slot che
 * hanno già una regola dedicata sul valore (vedi {@link #DEDICATED_SLOTS}), così l'errore è segnalato con il codice
 * specifico e le regole restano indipendenti.
 */
@Component
@RequiredArgsConstructor
public class R14Assertion extends AbstractShieldAssertion {

    /** Slot il cui valore è già verificato da una regola dedicata. */
    static final Set<String> DEDICATED_SLOTS = Set.of(
            "languageCode",                             // R164
            "repositoryUniqueId",                       // R18, R167, R218
            "sourcePatientId",                          // R20, R171
            "urn:ita:2022:documentSigned",              // R229, R232
            "urn:ita:2022:description",                 // R161
            "urn:ihe:iti:xds:2013:referenceIdList",     // R226
            "urn:ita:2022:administrativeRequest",       // R228, R231
            "size",                                     // R19, R170
            "hash",                                     // R16, R163
            "creationTime",                             // R15, R162
            "serviceStartTime",                         // R168
            "serviceStopTime",                          // R169
            "urn:ihe:iti:xds:2024:SubjectApplication",  // R230, R233
            "codingScheme",                             // R185, R187, R189, R191, R193, R195, R198, R204
            "authorRole",                               // R25, R91, R177, R179
            "authorInstitution",                        // R25, R91, R173, R174
            "authorPerson",                             // R25, R91, R175, R176
            "authorSpecialty",                          // R180
            "authorTelecommunication",                  // R182
            "submissionTime",                           // R87, R203
            "SubmissionSetStatus");                     // R148

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SUBMIT_OBJECTS_REQUEST_SLOTS);
        for (int i = 0; slots != null && i < slots.getLength(); i++) {
            Element slot = (Element) slots.item(i);
            String name = slot.getAttribute("name").trim();
            if (name.isEmpty() || DEDICATED_SLOTS.contains(name)) {
                continue; // nome assente: è compito di R13; slot con regola dedicata
            }
            if (!hasValue(slot)) {
                return ShieldChecks.result(false, Map.of("$SLOT_NAME$", name));
            }
        }
        return ShieldChecks.ok();
    }

    /** {@code true} se lo slot ha almeno un Value non vuoto. */
    private static boolean hasValue(Element slot) {
        NodeList values = slot.getElementsByTagNameNS("*", "Value");
        for (int v = 0; v < values.getLength(); v++) {
            if (ShieldChecks.present(values.item(v).getTextContent())) {
                return true;
            }
        }
        return false;
    }
}
