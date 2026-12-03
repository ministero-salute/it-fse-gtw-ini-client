package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R25 - Wrong value of DocumentEntry.author.
 * <p>
 * Ogni Classification author del DocumentEntry ({@code urn:uuid:93606bcf-…}) deve avere i tre slot valorizzati e
 * corretti (vedi {@link ShieldAuthorChecks}). Uno slot assente, senza valori o con un valore vuoto è un errore,
 * come l'assenza della Classification author.
 */
@Component
@RequiredArgsConstructor
public class R25Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(ShieldAuthorChecks.isValid("R25",
                xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION)));
    }
}
