package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import lombok.RequiredArgsConstructor;

/**
 * PFC1 - Signature of the assertion not valid: la firma dell'Assertion deve essere valida con la chiave
 * pubblica del certificato contenuto nel suo KeyInfo.
 * <p>La verifica avviene su una copia del documento, così l'assertion non modifica il messaggio inviato.
 */
@Component
@RequiredArgsConstructor
public class PFC1Assertion extends AbstractShieldAssertion {

    private final XPathUtility xPathUtility;

    @Override
    public AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
        NodeList signatures = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_SIGNATURE);
        if (signatures == null || signatures.getLength() == 0) {
            // L'assenza della firma non è un errore PFC1.
            return ShieldChecks.ok();
        }
        java.security.cert.X509Certificate certificate = ShieldChecks.parseCertificate(
                xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_SIGNATURE_X509_CERTIFICATE));
        if (certificate == null) {
            // Certificato assente o illeggibile: è compito di PFC4/PFC5/PFC6.
            return ShieldChecks.ok();
        }
        try {
            org.w3c.dom.Document copy = copyOf(document);
            NodeList assertions = copy.getElementsByTagNameNS("urn:oasis:names:tc:SAML:2.0:assertion", "Assertion");
            for (int i = 0; i < assertions.getLength(); i++) {
                ((Element) assertions.item(i)).setIdAttribute("ID", true);
            }
            Element signature = (Element) copy.getElementsByTagNameNS(XMLSignature.XMLNS, "Signature").item(0);
            DOMValidateContext context = new DOMValidateContext(certificate.getPublicKey(), signature);
            // L'header SAML del gateway usa un digest SHA-1, che la secure validation del JDK rifiuterebbe.
            context.setProperty("org.jcp.xml.dsig.secureValidation", Boolean.FALSE);
            XMLSignature xmlSignature = XMLSignatureFactory.getInstance("DOM").unmarshalXMLSignature(context);
            if (xmlSignature.validate(context)) {
                return ShieldChecks.ok();
            }
            return ShieldChecks.result(false, java.util.Map.of("$ERROR$", "signature or digest mismatch"));
        } catch (Exception ex) {
            return ShieldChecks.result(false, java.util.Map.of("$ERROR$", String.valueOf(ex.getMessage())));
        }
    }

    private static org.w3c.dom.Document copyOf(SOAPPart document) throws Exception {
        javax.xml.parsers.DocumentBuilderFactory factory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        org.w3c.dom.Document copy = factory.newDocumentBuilder().newDocument();
        copy.appendChild(copy.importNode(document.getDocumentElement(), true));
        return copy;
    }
}
