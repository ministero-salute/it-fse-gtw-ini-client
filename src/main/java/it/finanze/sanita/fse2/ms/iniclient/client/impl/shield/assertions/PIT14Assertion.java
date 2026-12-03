package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PIT14Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    
    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {

        // L'attributo subject-id può mancare (ricerche del Gateway con use_subject_as_author=false):
        // l'assenza dove è obbligatorio è verificata da PIT2.
        NodeList attributes = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.SHIELD_PIT2_SUBJECT_ID_ATTRIBUTE);
        if (attributes == null || attributes.getLength() == 0) {
            return AssertionResultDto.builder()
                    .output(true)
                    .messageParameters(null)
                    .build();
        }

        NodeList nodes = xPathUtility.extractNodes(
                document,
                EnvelopeXPathEnum.PIT14_SUBJECT_ID_VALUES);

        // Se presente, deve esserci un solo valore e deve essere valorizzato.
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