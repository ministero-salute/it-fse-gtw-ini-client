package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R17 - Missing DocumentEntry.author
 * <p>
 * La Classification author del DocumentEntry ({@code urn:uuid:93606bcf-…}) deve essere presente, con i tre slot
 * authorRole, authorInstitution e authorPerson (vedi {@link ShieldAuthorChecks#hasAllSlots}). Il valore dei campi è
 * verificato da R25.
 */
@Component
@RequiredArgsConstructor
public class R17Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(ShieldAuthorChecks.hasAllSlots("R17",
                xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION)));
    }
}
