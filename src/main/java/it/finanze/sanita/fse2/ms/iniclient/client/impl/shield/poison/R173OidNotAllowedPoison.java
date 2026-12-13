package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R173: authorInstitution con un OID numerico valido ma non tra i sistemi di codifica delle strutture
 * sanitarie della Tabella 5.2-1 (qui l'OID del MEF, usato per i codici fiscali).
 */
@Component
@RequiredArgsConstructor
public class R173OidNotAllowedPoison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_DE_AUTHOR_INSTITUTION_VALUES,
                "GTW_NAME^^^^^&2.16.840.1.113883.2.9.4.3.2&ISO^^^^GTW_STRUCTURE");
        return cloned;
    }
}
