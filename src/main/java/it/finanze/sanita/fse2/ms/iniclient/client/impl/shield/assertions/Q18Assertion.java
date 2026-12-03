package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q18 - Mismatch between $XDSDocumentEntryTypeCode and type in assertion
 * <p>
 * Se la query filtra per {@code $XDSDocumentEntryTypeCode}, il codice deve coincidere con quello di {@code hl7:type} dell'asserzione. Il formato è compito di Q12 e PIT21.
 */
@Component
public class Q18Assertion extends AbstractShieldQueryAssertion {

    public Q18Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        List<String> values = slots(document).get("$XDSDocumentEntryTypeCode");
        if (values == null) {
            return ShieldChecks.ok();
        }
        java.util.regex.Matcher header = ShieldChecks.HL7_TYPE.matcher(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SAML_HL7_TYPE_VALUES));
        List<String> items = allItems(values);
        if (!header.matches() || items == null) {
            return ShieldChecks.ok();
        }
        for (String item : items) {
            String code = typeCode(item);
            if (code != null && !code.equals(header.group(1))) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
