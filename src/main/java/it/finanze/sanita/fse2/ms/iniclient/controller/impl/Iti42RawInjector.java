/* SPDX-License-Identifier: AGPL-3.0-or-later */
package it.finanze.sanita.fse2.ms.iniclient.controller.impl;

import java.io.ByteArrayInputStream;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.transform.dom.DOMSource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.Document;

import io.swagger.v3.oas.annotations.Operation;
import it.finanze.sanita.fse2.ms.iniclient.client.IIniClient;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldException;
import oasis.names.tc.ebxml_regrep.xsd.rs._3.RegistryResponseType;

/** Internal diagnostic endpoint. Valid requests really reach the configured registry. */
@RestController
@RequestMapping("/internal/iti-42")
public class Iti42RawInjector {
    private static final int MAX_REQUEST_BYTES = 2 * 1024 * 1024;
    private final IIniClient client;

    public Iti42RawInjector(IIniClient client) {
        this.client = client;
    }

    @PostMapping(value = "/raw", consumes = {"application/soap+xml", "application/xml", "text/xml"})
    @Operation(summary = "Invia un envelope SOAP 1.2 ITI-42 tramite Shield",
            description = "Solo diagnostica interna: inoltra realmente al registro configurato, senza dry-run. "
                    + "Non firma né modifica l'XML. Non ripetere automaticamente invii falliti.")
    public ResponseEntity<?> publish(@RequestBody byte[] xml) {
        Document document;
        if (xml.length > MAX_REQUEST_BYTES) {
            return problem(HttpStatus.PAYLOAD_TOO_LARGE, "SOAP request exceeds limit");
        }
        try {
            var factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);
            var builder = factory.newDocumentBuilder();
            builder.setErrorHandler(new org.xml.sax.helpers.DefaultHandler());
            document = builder.parse(new ByteArrayInputStream(xml));
            var root = document.getDocumentElement();
            if (!"Envelope".equals(root.getLocalName())
                    || !SOAPConstants.URI_NS_SOAP_1_2_ENVELOPE.equals(root.getNamespaceURI())) {
                return problem(HttpStatus.BAD_REQUEST, "Expected a SOAP 1.2 ITI-42 envelope");
            }
            var bodies = root.getElementsByTagNameNS(SOAPConstants.URI_NS_SOAP_1_2_ENVELOPE, "Body");
            if (bodies.getLength() != 1 || bodies.item(0).getParentNode() != root) {
                return problem(HttpStatus.BAD_REQUEST, "Expected a SOAP 1.2 ITI-42 envelope");
            }
            var operations = ((org.w3c.dom.Element) bodies.item(0)).getElementsByTagNameNS(
                    "urn:oasis:names:tc:ebxml-regrep:xsd:lcm:3.0", "SubmitObjectsRequest");
            long elements = java.util.stream.IntStream.range(0, bodies.item(0).getChildNodes().getLength())
                    .filter(i -> bodies.item(0).getChildNodes().item(i).getNodeType() == org.w3c.dom.Node.ELEMENT_NODE)
                    .count();
            if (operations.getLength() != 1 || operations.item(0).getParentNode() != bodies.item(0) || elements != 1) {
                return problem(HttpStatus.BAD_REQUEST, "Expected an ITI-42 SubmitObjectsRequest");
            }
        } catch (Exception exception) {
            return problem(HttpStatus.BAD_REQUEST, "Invalid SOAP XML; no ITI-42 registration was transmitted");
        }
        try {
            var message = MessageFactory.newInstance(SOAPConstants.SOAP_1_2_PROTOCOL).createMessage();
            message.getSOAPPart().setContent(new DOMSource(document));
            message.saveChanges();
            RegistryResponseType result = client.sendRawData(message.getSOAPPart());
            boolean success = "urn:oasis:names:tc:ebxml-regrep:ResponseStatusType:Success".equals(result.getStatus());
            return ResponseEntity.status(success ? HttpStatus.OK : HttpStatus.BAD_GATEWAY)
                    .cacheControl(org.springframework.http.CacheControl.noStore())
                    .body(java.util.Map.of("outcome", success ? "INI_SUCCESS" : "INI_REJECTED", "sent", true));
        } catch (Exception exception) {
            for (Throwable cause = exception; cause != null; cause = cause.getCause()) {
                if (cause instanceof ShieldException rejection) {
                    var detail = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_ENTITY,
                            "Shield rejected ITI-42 request (" + rejection.getFault().name()
                                    + "); no ITI-42 registration was transmitted");
                    detail.setProperty("rule", rejection.getFault().name());
                    detail.setProperty("sent", false);
                    return ResponseEntity.unprocessableEntity()
                            .cacheControl(org.springframework.http.CacheControl.noStore()).body(detail);
                }
            }
            return problem(HttpStatus.BAD_GATEWAY,
                    "Raw ITI-42 transport or response failure; delivery may be unknown. Do not retry automatically");
        }
    }

    private ResponseEntity<ProblemDetail> problem(HttpStatus status, String detail) {
        return ResponseEntity.status(status).cacheControl(org.springframework.http.CacheControl.noStore())
                .body(ProblemDetail.forStatusAndDetail(status, detail));
    }
}
