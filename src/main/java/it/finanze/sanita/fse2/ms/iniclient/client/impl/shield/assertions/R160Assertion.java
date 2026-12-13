package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * R160 - Wrong value of DocumentEntry.mimeType
 * <p>
 * Se l'attributo {@code mimeType} dell'ExtrinsicObject è valorizzato, deve appartenere al value set dei MIME type
 * ammessi ({@link ShieldValueSets#MIME_TYPE_CODES}). Un attributo assente o vuoto non viene segnalato qui: è compito
 * di R12.
 */
@Component
@RequiredArgsConstructor
public class R160Assertion extends AbstractShieldAssertion {

    private final ShieldXPathSupport shieldXPath;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        for (String value : shieldXPath.extractAll(document, EnvelopeXPathEnum.SHIELD_EXTRINSIC_OBJECT_MIME_TYPE)) {
            if (!ShieldChecks.present(value)) {
                continue; // mimeType assente o vuoto: è compito di R12
            }
            if (!ShieldValueSets.MIME_TYPE_CODES.contains(value)) {
                return ShieldChecks.result(false, null);
            }
        }
        return ShieldChecks.result(true, null);
    }
}
