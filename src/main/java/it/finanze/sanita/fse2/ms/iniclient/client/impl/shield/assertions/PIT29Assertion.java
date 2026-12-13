package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT29 - Wrong attribute value or authority not known of $RESOURCEIDURN$
 * <p>
 * Che il valore sia corretto e che l'autorità sia nota lo sa solo INI: qui si verifica solo che ogni valore
 * valorizzato di {@code resource-id} rispetti il formato dell'affinity domain, codice fiscale con l'OID del MEF
 * ({@code ZNRMA86L11B157N^^^&2.16.840.1.113883.2.9.4.3.2&ISO}). Il valore assente o vuoto è compito di PIT45,
 * il numero di valori di PIT30.
 */
@Component
@RequiredArgsConstructor
public class PIT29Assertion extends AbstractShieldAssertion {

    private static final Map<String, String> PARAMETERS = Map.of("$RESOURCEIDURN$", "urn:oasis:names:tc:xacml:1.0:resource:resource-id");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SAML_RESOURCE_ID_VALUES)) {
            if (!ShieldChecks.present(value)) {
                continue; // resource-id vuoto: è compito di PIT45
            }
            if (!ShieldChecks.matches(ShieldChecks.PATIENT_ID, value)) {
                return ShieldChecks.result(false, PARAMETERS);
            }
        }
        return ShieldChecks.result(true, PARAMETERS);
    }
}
