package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R200 - Wrong value of uniqueId: it is empty
 * <p>
 * L'uniqueId del DocumentEntry ({@code urn:uuid:2e82c1f6-…}) e quello del SubmissionSet ({@code urn:uuid:96fdda7c-…}),
 * se l'attributo {@code value} è presente, devono essere valorizzati. Il formato è compito di R80 e R115.
 * <p>
 * L'ExternalIdentifier o l'attributo {@code value} assenti sono compito di R84 (DocumentEntry) e R119 (SubmissionSet).
 */
@Component
@RequiredArgsConstructor
public class R200Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (EnvelopeXPathEnum xpath : List.of(EnvelopeXPathEnum.SHIELD_DE_UNIQUE_ID_VALUE, EnvelopeXPathEnum.SHIELD_SS_UNIQUE_ID_VALUE)) {
            for (String value : shieldXPath.extractAll(document, xpath)) {
                if (!ShieldChecks.present(value)) {
                    return ShieldChecks.result(false, null);
                }
            }
        }
        return ShieldChecks.ok();
    }
}
