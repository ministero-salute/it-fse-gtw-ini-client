package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R33 - Mismatch between homeCommunityId of DocumentEntry.confidentialityCode and DocumentEntry.homeCommunityId.
 * <p>
 * L'homeCommunityId è l'attributo {@code home}. Se il Classification DocumentEntry.confidentialityCode lo dichiara, deve coincidere con il
 * {@code home} del ExtrinsicObject. Se non lo dichiara la regola passa: l'homeCommunityId è facoltativo.
 */
@Component
@RequiredArgsConstructor
public class R33Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList owners = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT);
        String ownerHome = owners == null || owners.getLength() == 0
                ? ""
                : ((Element) owners.item(0)).getAttribute("home").trim();

        NodeList elements = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION);
        for (int i = 0; elements != null && i < elements.getLength(); i++) {
            String home = ((Element) elements.item(i)).getAttribute("home").trim();
            if (ShieldChecks.present(home) && !home.equals(ownerHome)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
