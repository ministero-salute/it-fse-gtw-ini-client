package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R85 - Missing SubmissionSet.entryUUID.
 * <p>
 * L'entryUUID del SubmissionSet è l'attributo {@code id} del RegistryPackage (come {@code ExtrinsicObject/@id} per
 * il DocumentEntry, R11): deve essere presente e non vuoto.
 */
@Component
@RequiredArgsConstructor
public class R85Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il valore deve essere presente e non vuoto.
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_ID);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
