package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q3 - Wrong response option value
 * <p>
 * {@code ResponseOption/@returnType} deve essere {@code ObjectRef} o {@code LeafClass}. Se manca è compito di Q2.
 */
@Component
public class Q3Assertion extends AbstractShieldQueryAssertion {

    public Q3Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        String returnType = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_RESPONSE_OPTION_RETURN_TYPE);
        if (!ShieldChecks.present(returnType)) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(ShieldValueSets.RETURN_TYPE.contains(returnType));
    }
}
