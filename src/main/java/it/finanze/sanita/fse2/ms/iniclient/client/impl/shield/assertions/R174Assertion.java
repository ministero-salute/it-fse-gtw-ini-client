package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R174 - Wrong format value of authorInstitution
 * <p>
 * Se lo slot {@code authorInstitution} dell'author del DocumentEntry o del SubmissionSet è presente, deve avere almeno
 * un valore e ogni valore deve rispettare il formato XON ({@link ShieldChecks#XON}). La Classification author o lo
 * slot assenti sono compito di R17 / R219.
 */
@Component
@RequiredArgsConstructor
public class R174Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (EnvelopeXPathEnum xpath : List.of(EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION,
                EnvelopeXPathEnum.SHIELD_SS_AUTHOR_CLASSIFICATION)) {
            NodeList authors = xPathUtility.extractNodes(document, xpath);
            if (!ShieldAuthorChecks.hasValues("R174", authors, "authorInstitution")
                    || !ShieldAuthorChecks.valuesMatch("R174", authors, "authorInstitution",
                            value -> ShieldChecks.matches(ShieldChecks.XON, value))) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.ok();
    }
}
