package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R219 - Missing SubmissionSet.author
 * <p>
 * Come R17, sulla Classification author del SubmissionSet ({@code urn:uuid:a7058bb9-…}): deve essere presente, con i
 * tre slot authorRole, authorInstitution e authorPerson (vedi {@link ShieldAuthorChecks#hasAllSlots}). Il valore dei
 * campi è verificato da R91.
 */
@Component
@RequiredArgsConstructor
public class R219Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(ShieldAuthorChecks.hasAllSlots("R219",
                xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION)));
    }
}
