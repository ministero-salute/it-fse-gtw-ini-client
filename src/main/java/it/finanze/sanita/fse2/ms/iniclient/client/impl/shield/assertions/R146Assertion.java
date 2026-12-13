package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R146 - SubmissionSet $SUBMISSIONSET_ID$ not associated to an object
 * <p>
 * Il SubmissionSet (RegistryPackage) deve essere il {@code sourceObject} di almeno un'Association {@code HasMember}: è
 * il lato del SubmissionSet di R154, che controlla il {@code targetObject} verso il DocumentEntry. In
 * {@code $SUBMISSIONSET_ID$} si riporta l'{@code id} del RegistryPackage.
 * <p>
 * Se l'Association {@code HasMember} è assente la regola passa: è compito di R153. Un RegistryPackage senza {@code id}
 * è compito di R85.
 */
@Component
@RequiredArgsConstructor
public class R146Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        if (xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION).getLength() == 0) {
            return ShieldChecks.ok(); // Association HasMember assente: è compito di R153
        }
        String submissionSetId = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        if (!ShieldChecks.present(submissionSetId)) {
            return ShieldChecks.ok(); // RegistryPackage senza id: è compito di R85
        }
        if (!shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_HAS_MEMBER_ASSOCIATION_SOURCE_OBJECT).contains(submissionSetId)) {
            return ShieldChecks.result(false, Map.of("$SUBMISSIONSET_ID$", submissionSetId));
        }
        return ShieldChecks.ok();
    }
}
