package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.XPathUtility;
import lombok.RequiredArgsConstructor;

/**
 * Poison per R4: classifica il RegistryPackage con il nodo del DocumentEntry (urn:uuid:7edca82f-…) al posto di quello del SubmissionSet.
 */
@Component
@RequiredArgsConstructor
public class R4Poison extends AbstractShieldPoison {

    private final XPathUtility xPathUtility;

    @Override
    public SOAPPart mutate(SOAPPart document) throws XPathExpressionException {
        SOAPPart cloned = cloneSoapPart(document);
        xPathUtility.injectText(cloned, EnvelopeXPathEnum.SHIELD_SUBMISSION_SET_CLASSIFICATION_NODE, "urn:uuid:7edca82f-054d-47f2-a032-9b2a5b5186c1");
        return cloned;
    }
}
