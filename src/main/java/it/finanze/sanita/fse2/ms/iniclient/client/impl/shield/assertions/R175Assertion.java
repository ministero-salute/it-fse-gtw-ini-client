package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R175 - Wrong value of authorPerson: it is empty
 * <p>
 * Se lo slot {@code authorPerson} dell'author del DocumentEntry o del SubmissionSet è presente, deve avere almeno un
 * valore e nessun valore vuoto (vedi {@link ShieldAuthorChecks#hasValues}). Lo slot assente è compito di R17 / R219,
 * il valore di R25 / R91 e R176.
 */
@Component
@RequiredArgsConstructor
public class R175Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(
                ShieldAuthorChecks.hasValues("R175",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION), "authorPerson")
                && ShieldAuthorChecks.hasValues("R175",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION), "authorPerson"));
    }
}
