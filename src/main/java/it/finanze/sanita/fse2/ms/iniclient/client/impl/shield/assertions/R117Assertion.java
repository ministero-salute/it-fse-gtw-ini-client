package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R117 - Missing SubmissionSet.patientId
 * <p>
 * L'{@code ExternalIdentifier} XDSSubmissionSet.patientId deve essere presente e avere l'attributo {@code value}. Il valore non viene
 * controllato qui: il formato e il valore vuoto sono compito delle regole sul valore (R103 (formato), R150/PFA8 (coerenza)).
 */
@Component
@RequiredArgsConstructor
public class R117Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SS_PATIENT_ID);
        // L'ExternalIdentifier deve esserci.
        if (nodes == null || nodes.getLength() == 0) {
            return ShieldChecks.result(false, null);
        }
        // Deve avere l'attributo value (anche vuoto: il valore vuoto è compito delle regole sul valore).
        for (int i = 0; i < nodes.getLength(); i++) {
            if (!((Element) nodes.item(i)).hasAttribute("value")) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
