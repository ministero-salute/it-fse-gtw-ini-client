package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT21 - Wrong attribute value of $TYPEURN$.
 * <p>
 * Ogni valore di {@code urn:oasis:names:tc:xspa:1.0:resource:hl7:type} deve avere il formato
 * {@code ('CODICE^^2.16.840.1.113883.6.1')}, con CODICE tra le tipologie documentali ammesse
 * ({@link ShieldValueSets#DOCUMENT_TYPE_CODES}, allineato a {@code DocumentTypeEnum} del dispatcher).
 * Un valore vuoto non è consentito. Se l'attributo è assente la regola passa: l'assenza è verificata da PIT2.
 */
@Component
@RequiredArgsConstructor
public class PIT21Assertion extends AbstractShieldAssertion {

    /** {@code ('CODICE^^2.16.840.1.113883.6.1')}: il gruppo 1 è il codice. */
    static final Pattern HL7_TYPE_FORMAT = Pattern.compile("^\\('([0-9]+-[0-9])\\^\\^2\\.16\\.840\\.1\\.113883\\.6\\.1'\\)$");

    private static final Map<String, String> PARAMETERS = Map.of("$TYPEURN$", "urn:oasis:names:tc:xspa:1.0:resource:hl7:type");

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList values = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES);
        for (int i = 0; values != null && i < values.getLength(); i++) {
            String value = values.item(i).getTextContent();
            Matcher matcher = HL7_TYPE_FORMAT.matcher(value == null ? "" : value.trim());
            // Formato errato oppure codice non tra quelli ammessi.
            if (!matcher.matches() || !ShieldValueSets.DOCUMENT_TYPE_CODES.contains(matcher.group(1))) {
                return ShieldChecks.result(false, PARAMETERS);
            }
        }
        return ShieldChecks.result(true, PARAMETERS);
    }
}
