package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R218 - Wrong value of DocumentEntry.RepositoryUniqueID
 * <p>
 * Ogni valore valorizzato di {@code repositoryUniqueId} deve rispettare il formato dell'affinity domain ({@code 2.16.840.1.113883.2.9.2.<regione>.4.5.<…>}). Slot assente e valore vuoto sono compito di R18 e R167.
 */
@Component
@RequiredArgsConstructor
public class R218Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_DE_REPOSITORY_UNIQUE_ID_VALUE)) {
            if (!ShieldChecks.present(value)) {
                continue; // assente o vuoto: è compito di R18/R167
            }
            if (!(ShieldChecks.matches(ShieldChecks.REPOSITORY_UNIQUE_ID, value))) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
