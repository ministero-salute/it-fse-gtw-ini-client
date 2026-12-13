package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class R8Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        String value = xPathUtility.extract(
                document, EnvelopeXPathEnum.R8_ASSOCIATION_CLASSIFICATION_OBJECTTYPE);

        // L'objectType deve essere valorizzato (un valore vuoto è un errore) e uguale a quello atteso.

        boolean output = ShieldChecks.present(value)

                && "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification".equals(value);

        // Id della Classification nel messaggio di errore ($association_ID$).
        String classificationId = xPathUtility.extract(
                document, EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION_ID);

        return AssertionResultDto.builder()
                .output(output)
                .messageParameters(java.util.Map.of("$association_ID$", classificationId == null ? "" : classificationId))
                .build();
    }
    
}