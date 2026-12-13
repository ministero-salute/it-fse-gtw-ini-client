package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R25 - Wrong value of DocumentEntry.author.
 * <p>
 * Ogni campo valorizzato della Classification author del DocumentEntry ({@code urn:uuid:93606bcf-…}) deve essere
 * corretto (vedi {@link ShieldAuthorChecks#isValid}): se uno dei tre è errato la regola fallisce.
 * <p>
 * Se la Classification o uno slot sono assenti la regola passa: è compito di R17. Un valore vuoto o mancante è compito
 * di R175 (authorPerson), R177 (authorRole) e R173 / R174 (authorInstitution).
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
