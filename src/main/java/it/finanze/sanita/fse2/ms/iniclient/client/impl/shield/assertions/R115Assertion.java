package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.regex.Pattern;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R115 - Wrong value of SubmissionSet.uniqueId.
 * <p>
 * Come da affinity domain, {@code XDSSubmissionSet.uniqueId} è un OID di sole cifre nel formato
 * {@code 2.16.840.1.113883.2.9.2.[REGIONE oppure INI].4.3.X}, dove X identifica l'istanza di SubmissionSet
 * (es. {@code 2.16.840.1.113883.2.9.2.50.4.3.123}).
 * <p>
 * Un valore vuoto è compito di R200; l'ExternalIdentifier o l'attributo {@code value} assenti di R119.
 */
@Component
@RequiredArgsConstructor
public class R115Assertion extends AbstractShieldAssertion {

    /** {@code 2.16.840.1.113883.2.9.2.<regione o INI>.4.3.<istanza>}: ogni componente è numerico. */
    static final Pattern SUBMISSION_SET_UNIQUE_ID = Pattern.compile("^2\\.16\\.840\\.1\\.113883\\.2\\.9\\.2\\.[0-9]+\\.4\\.3\\.[0-9]+(\\.[0-9]+)*$");

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        List<String> values = shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID_VALUE);
        // ExternalIdentifier o attributo value assenti: è compito di R119.
        if (values.isEmpty()) {
            return ShieldChecks.result(true, null);
        }
        for (String value : values) {
            if (!ShieldChecks.present(value)) {
                continue; // valore vuoto: è compito di R200
            }
            if (!ShieldChecks.matches(SUBMISSION_SET_UNIQUE_ID, value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
