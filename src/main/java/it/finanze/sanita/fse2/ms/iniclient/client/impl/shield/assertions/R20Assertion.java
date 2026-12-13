package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R20 - Missing DocumentEntry.sourcePatientId
 * <p>
 * Lo slot {@code sourcePatientId} deve esserci ed essere valorizzato. Il formato del valore è compito di R171.
 */
@Component
@RequiredArgsConstructor
public class R20Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document)
            throws XPathExpressionException {

        String value = xPathUtility.extract(
                document,
                EnvelopeXPathEnum.R20_DOCUMENTENTRY_SOURCEPATIENTID);

        boolean output =
                value != null &&
                !value.isBlank();

        return AssertionResultDto.builder()
                .output(output)
                .messageParameters(null)
                .build();
    }
}