package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Pattern;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Controlli sui tre slot dell'autore (authorRole, authorInstitution, authorPerson), comuni alla Classification
 * author del DocumentEntry e del SubmissionSet.
 * <p>
 * Presenza e valore sono verificati da regole diverse:
 * <ul>
 * <li>presenza della Classification e dei tre slot: R17 (DocumentEntry) e R219 (SubmissionSet), con
 * {@link #hasAllSlots};</li>
 * <li>valore di ogni campo valorizzato: R25 (DocumentEntry) e R91 (SubmissionSet), con {@link #isValid};</li>
 * <li>slot presente ma senza valori o con un valore vuoto: R175 (authorPerson), R177 (authorRole) e R174
 * (authorInstitution), con {@link #hasValues}; il valore vuoto di authorInstitution è intercettato prima da R173. Lo
 * stesso controllo vale per gli slot facoltativi authorSpecialty (R180) e authorTelecommunication (R182).</li>
 * </ul>
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ShieldAuthorChecks {

    /** Slot obbligatori della Classification author. */
    public static final List<String> AUTHOR_SLOTS = List.of("authorRole", "authorInstitution", "authorPerson");

    /** authorPerson: codice fiscale (16 caratteri) con OID del MEF, in formato XCN. */
    public static final Pattern AUTHOR_PERSON = Pattern.compile("^[A-Za-z0-9]{16}\\^{8}&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.2&ISO$");

    /**
     * {@code true} se c'è almeno una Classification author e ognuna ha i tre slot {@link #AUTHOR_SLOTS}. Il contenuto
     * degli slot non viene verificato.
     */
    public static boolean hasAllSlots(String rule, NodeList authors) {
        if (authors == null || authors.getLength() == 0) {
            log.warn("{}: Classification author assente", rule);
            return false;
        }
        for (int i = 0; i < authors.getLength(); i++) {
            Element author = (Element) authors.item(i);
            for (String slotName : AUTHOR_SLOTS) {
                if (slotValues(author, slotName) == null) {
                    log.warn("{}: slot {} assente", rule, slotName);
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * {@code true} se ogni valore valorizzato dei tre slot è corretto: {@code authorRole} tra i ruoli ammessi,
     * {@code authorInstitution} in formato XON (come la locality), {@code authorPerson} codice fiscale con OID del MEF.
     * <p>
     * Classification o slot assenti e valori vuoti non vengono verificati: la presenza è compito di R17 / R219, il
     * valore vuoto di R175 (authorPerson), R177 (authorRole) e R173 / R174 (authorInstitution).
     */
    public static boolean isValid(String rule, NodeList authors) {
        for (int i = 0; authors != null && i < authors.getLength(); i++) {
            Element author = (Element) authors.item(i);
            boolean valid = slotMatches(rule, author, "authorRole", ShieldValueSets.ROLE_CODES::contains)
                    && slotMatches(rule, author, "authorInstitution", value -> ShieldChecks.matches(ShieldChecks.XON, value))
                    && slotMatches(rule, author, "authorPerson", value -> ShieldChecks.matches(AUTHOR_PERSON, value));
            if (!valid) {
                return false;
            }
        }
        return true;
    }

    /**
     * {@code true} se ogni slot {@code slotName} presente nelle Classification author ha almeno un valore e nessun
     * valore vuoto. Gli slot assenti non vengono verificati: è compito di R17 / R219.
     */
    public static boolean hasValues(String rule, NodeList authors, String slotName) {
        for (int i = 0; authors != null && i < authors.getLength(); i++) {
            List<String> values = slotValues((Element) authors.item(i), slotName);
            if (values == null) {
                continue; // slot assente: è compito di R17 / R219
            }
            if (values.isEmpty() || values.stream().anyMatch(value -> !ShieldChecks.present(value))) {
                log.warn("{}: slot {} senza valori o con un valore vuoto", rule, slotName);
                return false;
            }
        }
        return true;
    }

    /**
     * {@code true} se in ogni Classification author ogni valore valorizzato dello slot {@code slotName} supera il
     * controllo. Lo slot assente e i valori vuoti non vengono verificati.
     */
    public static boolean valuesMatch(String rule, NodeList authors, String slotName, Predicate<String> check) {
        for (int i = 0; authors != null && i < authors.getLength(); i++) {
            if (!slotMatches(rule, (Element) authors.item(i), slotName, check)) {
                return false;
            }
        }
        return true;
    }

    /**
     * {@code true} se ogni valore valorizzato dello slot supera il controllo. Lo slot assente e i valori vuoti non
     * vengono verificati.
     */
    private static boolean slotMatches(String rule, Element author, String slotName, Predicate<String> check) {
        List<String> values = slotValues(author, slotName);
        if (values == null) {
            return true; // slot assente: è compito di R17 / R219
        }
        for (String value : values) {
            if (ShieldChecks.present(value) && !check.test(value)) {
                log.warn("{}: valore non valido per lo slot {}: '{}'", rule, slotName, value);
                return false;
            }
        }
        return true;
    }

    /** Valori (trimmati) dello slot figlio della Classification, {@code null} se lo slot non esiste. */
    private static List<String> slotValues(Element author, String slotName) {
        for (Node slot = author.getFirstChild(); slot != null; slot = slot.getNextSibling()) {
            if (slot instanceof Element slotElement && "Slot".equals(slotElement.getLocalName())
                    && slotName.equals(slotElement.getAttribute("name"))) {
                List<String> out = new ArrayList<>();
                NodeList values = slotElement.getElementsByTagNameNS("*", "Value");
                for (int i = 0; i < values.getLength(); i++) {
                    String value = values.item(i).getTextContent();
                    out.add(value == null ? "" : value.trim());
                }
                return out;
            }
        }
        return null;
    }
}
