package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * Q15 - Wrong $homeCommunityId value
 * <p>
 * Se valorizzato, {@code AdhocQuery/@home} (homeCommunityId) deve essere un URN OID ({@code urn:oid:…}).
 */
@Component
public class Q15Assertion extends AbstractShieldQueryAssertion {

    public Q15Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        String home = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_HOME);
        if (!ShieldChecks.present(home)) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(home.startsWith("urn:oid:") && ShieldChecks.matches(ShieldChecks.OID, home.substring("urn:oid:".length())));
    }
}
