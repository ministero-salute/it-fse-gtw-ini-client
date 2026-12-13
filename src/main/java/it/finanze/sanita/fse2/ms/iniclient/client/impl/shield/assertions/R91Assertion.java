package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R91 - Wrong value of SubmissionSet.author.
 * <p>
 * Come R25, sulla Classification author del SubmissionSet ({@code urn:uuid:a7058bb9-…}): ogni campo valorizzato deve
 * essere corretto (vedi {@link ShieldAuthorChecks#isValid}).
 * <p>
 * Se la Classification o uno slot sono assenti la regola passa: è compito di R219. Un valore vuoto o mancante è
 * compito di R175 (authorPerson), R177 (authorRole) e R173 / R174 (authorInstitution).
 */
@Component
@RequiredArgsConstructor
public class R91Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(ShieldAuthorChecks.isValid("R91",
                xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION)));
    }
}
