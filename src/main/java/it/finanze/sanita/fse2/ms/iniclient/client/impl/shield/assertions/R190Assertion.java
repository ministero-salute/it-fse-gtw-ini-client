package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R190 - Missing SubmissionSet.status
 * <p>
 * L'attributo {@code status} del RegistryPackage deve essere presente e valorizzato. Il valore ammesso è compito di R201.
 */
@Component
@RequiredArgsConstructor
public class R190Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Il valore deve essere presente e non vuoto.
        String value = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_STATUS);
        return ShieldChecks.result(ShieldChecks.present(value), null);
    }
}
