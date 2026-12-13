package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R153 - Missing association with SubmissionSet
 * <p>
 * Deve esistere almeno un'Association {@code HasMember}, quella che lega il SubmissionSet al DocumentEntry. Che il suo
 * {@code sourceObject} sia l'{@code id} del RegistryPackage è compito di R146.
 */
@Component
@RequiredArgsConstructor
public class R153Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList associations = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION);
        return ShieldChecks.result(associations != null && associations.getLength() > 0, null);
    }
}
