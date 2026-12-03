package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q2 - Missing response option value
 * <p>
 * {@code ResponseOption/@returnType} deve essere presente e valorizzato.
 */
@Component
public class Q2Assertion extends AbstractShieldQueryAssertion {

    public Q2Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        return ShieldChecks.result(ShieldChecks.present(xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_RESPONSE_OPTION_RETURN_TYPE)));
    }
}
