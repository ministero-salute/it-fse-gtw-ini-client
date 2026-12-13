package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R180 - Wrong value of authorSpecialty: it is empty
 * <p>
 * Lo slot {@code authorSpecialty} della Classification author è facoltativo: se è assente la regola passa. Se è presente,
 * nell'author del DocumentEntry o del SubmissionSet, deve avere almeno un valore e nessun valore vuoto (vedi
 * {@link ShieldAuthorChecks#hasValues}). Il formato del valore non viene verificato: l'affinity domain non lo definisce.
 */
@Component
@RequiredArgsConstructor
public class R180Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(
                ShieldAuthorChecks.hasValues("R180",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION), "authorSpecialty")
                && ShieldAuthorChecks.hasValues("R180",
                        xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION), "authorSpecialty"));
    }
}
