package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R177 - Wrong value of authorRole: it is empty
 * <p>
 * Se lo slot {@code authorRole} dell'author del DocumentEntry o del SubmissionSet è presente, deve avere almeno un
 * valore e nessun valore vuoto (vedi {@link ShieldAuthorChecks#hasValues}). Lo slot assente è compito di R17 / R219,
 * il valore di R25 / R91 e R179.
 */
@Component
@RequiredArgsConstructor
public class R177Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(
                ShieldAuthorChecks.hasValues("R177",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION), "authorRole")
                && ShieldAuthorChecks.hasValues("R177",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION), "authorRole"));
    }
}
