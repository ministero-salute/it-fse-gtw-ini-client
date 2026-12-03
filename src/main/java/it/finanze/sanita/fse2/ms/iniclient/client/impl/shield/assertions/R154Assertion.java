package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R154 - DocumentEntry $DOCUMENTENTRYUUID$ not associated to an object.
 * <p>
 * Ogni ExtrinsicObject (DocumentEntry) deve essere il {@code targetObject} di almeno un'{@code Association} della
 * richiesta (nella pubblicazione è la HasMember dal SubmissionSet). Un DocumentEntry senza id è compito di R11.
 */
@Component
@RequiredArgsConstructor
public class R154Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;
    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        java.util.Set<String> targets = new java.util.HashSet<>();
        NodeList associations = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_ASSOCIATIONS);
        for (int i = 0; associations != null && i < associations.getLength(); i++) {
            targets.add(((Element) associations.item(i)).getAttribute("targetObject").trim());
        }
        for (String id : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_ID)) {
            if (ShieldChecks.present(id) && !targets.contains(id)) {
                return ShieldChecks.result(false, Map.of("$DOCUMENTENTRYUUID$", id));
            }
        }
        return ShieldChecks.ok();
    }
}
