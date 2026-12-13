package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R37 - Mismatch between homeCommunityId of DocumentEntry.eventCodeList and DocumentEntry.homeCommunityId.
 * <p>
 * L'homeCommunityId è l'attributo {@code home}. Se il Classification DocumentEntry.eventCodeList lo dichiara, deve coincidere con il
 * {@code home} del ExtrinsicObject. Se non lo dichiara la regola passa: l'homeCommunityId è facoltativo.
 * <p>
 * L'eventCodeList è facoltativa: la regola si attiva solo se il metadato è presente. Se la Classification
 * eventCodeList è assente la regola passa; se è presente si effettua il controllo.
 */
@Component
@RequiredArgsConstructor
public class R37Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        // L'eventCodeList è facoltativa: se il metadato è assente la regola passa.
        if (xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION).getLength() == 0) {
            return ShieldChecks.ok();
        }
        NodeList owners = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT);
        String ownerHome = owners == null || owners.getLength() == 0
                ? ""
                : ((Element) owners.item(0)).getAttribute("home").trim();

        NodeList elements = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_EVENT_CODE_CLASSIFICATION);
        for (int i = 0; elements != null && i < elements.getLength(); i++) {
            String home = ((Element) elements.item(i)).getAttribute("home").trim();
            if (ShieldChecks.present(home) && !home.equals(ownerHome)) {
                return ShieldChecks.result(false);
            }
        }
        return ShieldChecks.ok();
    }
}
