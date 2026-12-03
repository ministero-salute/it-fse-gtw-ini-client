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
 * Controlli sui tre campi dell'autore (authorRole, authorInstitution, authorPerson), comuni alla Classification
 * author del DocumentEntry (R25) e del SubmissionSet (R91).
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ShieldAuthorChecks {

    /** authorPerson: codice fiscale (16 caratteri) con OID del MEF, in formato XCN. */
    public static final Pattern AUTHOR_PERSON = Pattern.compile("^[A-Za-z0-9]{16}\\^{8}&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.2&ISO$");

    /**
     * {@code true} se c'è almeno una Classification author e ognuna ha i tre slot presenti, valorizzati e corretti:
     * {@code authorRole} tra i ruoli ammessi, {@code authorInstitution} in formato XON (come la locality),
     * {@code authorPerson} codice fiscale con OID del MEF.
     */
    public static boolean isValid(String rule, NodeList authors) {
        if (authors == null || authors.getLength() == 0) {
            log.warn("{}: Classification author assente", rule);
            return false;
        }
        for (int i = 0; i < authors.getLength(); i++) {
            Element author = (Element) authors.item(i);
            boolean valid = isValid(rule, author, "authorRole", ShieldValueSets.ROLE_CODES::contains)
                    && isValid(rule, author, "authorInstitution", value -> ShieldChecks.matches(ShieldChecks.XON, value))
                    && isValid(rule, author, "authorPerson", value -> ShieldChecks.matches(AUTHOR_PERSON, value));
            if (!valid) {
                return false;
            }
        }
        return true;
    }

    /**
     * {@code true} se lo slot esiste, ha almeno un valore e ogni valore è valorizzato e supera il controllo.
     */
    private static boolean isValid(String rule, Element author, String slotName, Predicate<String> check) {
        List<String> values = slotValues(author, slotName);
        if (values == null || values.isEmpty()) {
            log.warn("{}: slot {} assente o senza valori", rule, slotName);
            return false;
        }
        for (String value : values) {
            if (!ShieldChecks.present(value) || !check.test(value)) {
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
