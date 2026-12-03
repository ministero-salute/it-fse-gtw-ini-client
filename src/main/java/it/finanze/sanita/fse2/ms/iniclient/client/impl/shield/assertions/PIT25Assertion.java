package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PIT25Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {

        NodeList nodes = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.PIT25_PURPOSE_OF_USE_VALUES);

        // Deve esserci un solo valore e deve essere valorizzato.
        boolean output = nodes != null
                && nodes.getLength() == 1
                && nodes.item(0).getTextContent() != null
                && !nodes.item(0).getTextContent().isBlank();

        return AssertionResultDto.builder()
                .output(output)
                .messageParameters(null)
                .build();
    }
    
}