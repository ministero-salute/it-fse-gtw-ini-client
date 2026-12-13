package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R23
 * <p>
 * Se la Classification author è assente la regola passa: è compito di R17.
 */
@Component
@RequiredArgsConstructor
public class R23Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // Classification author assente: è compito di R17.
        if (xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_CLASSIFICATION).getLength() == 0) {
            return ShieldChecks.ok();
        }
        String value = xPathUtility.extract(
                document, EnvelopeXPathEnum.R23_DOCUMENTENTRY_AUTHOR_OBJECTTYPE);

        // L'objectType deve essere valorizzato (un valore vuoto è un errore) e uguale a quello atteso.

        boolean output = ShieldChecks.present(value)

                && "urn:oasis:names:tc:ebxml-regrep:ObjectType:RegistryObject:Classification".equals(value);

        return AssertionResultDto.builder()
                .output(output)
                .messageParameters(null)
                .build();
    }
    
}