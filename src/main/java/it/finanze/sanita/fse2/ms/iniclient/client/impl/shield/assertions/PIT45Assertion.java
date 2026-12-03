package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PIT45 - No current patient id exists.
 * <p>
 * Il patient id dell'asserzione è l'attributo {@code urn:oasis:names:tc:xacml:1.0:resource:resource-id}
 * (codice fiscale dell'assistito): deve essere presente con almeno un AttributeValue valorizzato.
 */
@Component
@RequiredArgsConstructor
public class PIT45Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {

        NodeList nodes = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.PIT30_RESOURCE_ID_VALUES);

        // Deve esserci almeno un valore valorizzato.
        boolean output = false;
        for (int i = 0; nodes != null && i < nodes.getLength(); i++) {
            if (ShieldChecks.present(nodes.item(i).getTextContent())) {
                output = true;
                break;
            }
        }

        return AssertionResultDto.builder()
                .output(output)
                .messageParameters(null)
                .build();
    }
}
