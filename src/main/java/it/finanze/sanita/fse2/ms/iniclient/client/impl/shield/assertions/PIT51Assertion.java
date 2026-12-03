package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT51 - Mismatch between type code in header and body message: hl7:type della SAML uguale al typeCode della DocumentEntry.
 */
@Component
@RequiredArgsConstructor
public class PIT51Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String header = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES);
        String bodyCode = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_TYPE_CODE_NODE_REPRESENTATION);
        String bodyScheme = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_TYPE_CODE_CODING_SCHEME);
        // Devono essere valorizzati entrambi: se uno dei due manca non è possibile verificarne la coerenza.
        if (!ShieldChecks.present(header) || !ShieldChecks.present(bodyCode)) {
            return ShieldChecks.result(false, java.util.Map.of("$ERROR$",
                    !ShieldChecks.present(header) ? "missing hl7:type in header" : "missing typeCode in body"));
        }
        java.util.regex.Matcher matcher = ShieldChecks.HL7_TYPE.matcher(header.trim());
        boolean equal = matcher.matches()
                && matcher.group(1).equals(bodyCode)
                && (!ShieldChecks.present(bodyScheme) || matcher.group(2).equals(bodyScheme));
        if (equal) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(false, java.util.Map.of("$ERROR$",
                "header=" + header.trim() + ", body=" + bodyCode + "^^" + bodyScheme));
    }
}
