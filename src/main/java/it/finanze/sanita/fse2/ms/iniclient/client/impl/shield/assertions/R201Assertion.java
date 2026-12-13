package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R201 - Wrong value format of SubmissionSet.status
 * <p>
 * Se l'attributo {@code status} del RegistryPackage è valorizzato, deve essere {@code urn:oasis:names:tc:ebxml-regrep:StatusType:Approved}. Assenza e valore vuoto sono compito di R190.
 */
@Component
@RequiredArgsConstructor
public class R201Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_REGISTRY_PACKAGE_STATUS)) {
            if (!ShieldChecks.present(value)) {
                continue; // assente o vuoto: è compito di R190
            }
            if (!("urn:oasis:names:tc:ebxml-regrep:StatusType:Approved".equals(value))) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
