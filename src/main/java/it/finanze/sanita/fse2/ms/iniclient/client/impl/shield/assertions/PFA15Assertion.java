package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFA15 - Missing RepositoryUniqueId element
 * <p>
 * Lo slot {@code repositoryUniqueId} dell'ExtrinsicObject deve esserci (stesso controllo di R18). Il valore vuoto è compito di R167, il formato di R218.
 */
@Component
@RequiredArgsConstructor
public class PFA15Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Lo slot deve esistere (il valore è compito della regola "it is empty").
        NodeList slots = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_REPOSITORY_UNIQUE_ID);
        return ShieldChecks.result(slots != null && slots.getLength() > 0, null);
    }
}
