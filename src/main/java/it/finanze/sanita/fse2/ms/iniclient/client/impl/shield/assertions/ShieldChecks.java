package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Controlli comuni usati dalle assertion dello shield.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ShieldChecks {

	/** Codice fiscale (o identificativo di 16 caratteri) con OID del MEF: {@code CF^^^&2.16.840.1.113883.2.9.4.3.2&ISO}. */
	public static final Pattern PATIENT_ID = Pattern.compile("^[A-Za-z0-9]{16}\\^\\^\\^&2\\.16\\.840\\.1\\.113883\\.2\\.9\\.4\\.3\\.2&ISO$");
	/** Identificativo XCN dell'autore: {@code ID^^^^^^^^&OID&ISO}. */
	public static final Pattern XCN = Pattern.compile("^[^\\^]+\\^{8}&[0-9]+(\\.[0-9]+)*&ISO$");
	/** Organizzazione XON (stessa regola del dispatcher sulla locality). */
	public static final Pattern XON = Pattern.compile("^[^\\^]*\\^{5}&[^&]*&ISO\\^{4}[^\\^&]*$");
	/** OID numerico. */
	public static final Pattern OID = Pattern.compile("^[0-9]+(\\.[0-9]+)+$");
	/** Data XDS a 14 cifre. */
	public static final Pattern DTM14 = Pattern.compile("^\\d{14}$");

	private static final DateTimeFormatter DTM = DateTimeFormatter.ofPattern("uuuuMMddHHmmss").withResolverStyle(ResolverStyle.STRICT);

	public static boolean present(String value) {
		return value != null && !value.isBlank();
	}

	public static boolean matches(Pattern pattern, String value) {
		return value != null && pattern.matcher(value.trim()).matches();
	}

	public static boolean in(Collection<String> allowed, String value) {
		return value != null && allowed.contains(value.trim());
	}

	/**
	 * Data XDS {@code YYYYMMDDhhmmss} valida (rifiuta, ad esempio, il mese 13).
	 */
	public static LocalDateTime parseDtm(String value) {
		if (!matches(DTM14, value)) {
			return null;
		}
		try {
			return LocalDateTime.parse(value.trim(), DTM);
		} catch (DateTimeParseException ex) {
			return null;
		}
	}

	/** Identificativo univoco del documento: {@code OID^identificativo}, con l'eventuale prefisso {@code urn:oid:}. */
	public static final Pattern UNIQUE_ID = Pattern.compile("^(urn:oid:)?[0-9]+(\\.[0-9]+)+\\^.+$");
	/**
	 * Codici di organizzazione (regioni e province autonome, MDS e SASN di {@code SubjectOrganizationEnum} del
	 * dispatcher) come compaiono negli OID, cioè senza zeri iniziali (es. Emilia-Romagna 080 → 80).
	 */
	public static final String ORGANIZATION_CODES = "10|20|30|41|42|50|60|70|80|90|100|110|120|130|140|150|160|170|180|190|200|999|1";
	/** sourceId del SubmissionSet: {@code 2.16.840.1.113883.2.9.2.[CODICE]}, con il codice tra {@link #ORGANIZATION_CODES}. */
	public static final Pattern SOURCE_ID = Pattern.compile("^2\\.16\\.840\\.1\\.113883\\.2\\.9\\.2\\.(" + ORGANIZATION_CODES + ")$");
	/** repositoryUniqueId: {@code 2.16.840.1.113883.2.9.2.<regione>.4.5.<…>}. */
	public static final Pattern REPOSITORY_UNIQUE_ID = Pattern.compile("^2\\.16\\.840\\.1\\.113883\\.2\\.9\\.2\\.[0-9]+\\.4\\.5\\..+$");
	/** formatCode: OID (formati CDA) oppure codice letterale (es. PDF, SistemaTS-Prestazione, FHIRDocumentTelevisita). */
	public static final Pattern FORMAT_CODE = Pattern.compile("^([0-9]+(\\.[0-9]+)+|[A-Za-z][A-Za-z0-9-]*)$");
	/** Valore di hl7:type nella SAML: {@code ('CODICE^^CODING_SCHEME')}. */
	public static final Pattern HL7_TYPE = Pattern.compile("^\\('([^\\^']+)\\^\\^([^']+)'\\)$");

	/**
	 * Data SAML in formato ISO-8601 (es. {@code 2026-10-27T12:51:15.287Z}).
	 */
	public static java.time.Instant parseInstant(String value) {
		if (!present(value)) {
			return null;
		}
		try {
			return java.time.Instant.parse(value.trim());
		} catch (DateTimeParseException ex) {
			return null;
		}
	}

	/**
	 * {@code true} se l'elemento dichiara {@code xsi:type} uguale a {@code xs:string} (con qualunque prefisso
	 * associato al namespace XML Schema).
	 */
	public static boolean isXsString(org.w3c.dom.Element element) {
		String type = element.getAttributeNS(javax.xml.XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "type");
		if (!present(type)) {
			return false;
		}
		String[] parts = type.trim().split(":", 2);
		if (parts.length != 2 || !"string".equals(parts[1])) {
			return false;
		}
		String namespace = element.lookupNamespaceURI(parts[0]);
		return namespace == null ? "xs".equals(parts[0]) : javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI.equals(namespace);
	}

	/**
	 * Decodifica il certificato X.509 in Base64 della firma. Restituisce {@code null} se non è decodificabile.
	 */
	public static java.security.cert.X509Certificate parseCertificate(String base64) {
		if (!present(base64)) {
			return null;
		}
		try {
			byte[] der = java.util.Base64.getMimeDecoder().decode(base64.trim());
			return (java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X.509")
					.generateCertificate(new java.io.ByteArrayInputStream(der));
		} catch (Exception ex) {
			return null;
		}
	}

	/**
	 * {@code true} se la Classification ha lo slot {@code codingScheme} con almeno un valore e nessun valore vuoto.
	 * Il valore (l'OID) non viene verificato.
	 */
	public static boolean hasCodingScheme(org.w3c.dom.Node classification) {
		org.w3c.dom.NodeList children = classification.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			org.w3c.dom.Node slot = children.item(i);
			if (slot instanceof org.w3c.dom.Element element && "Slot".equals(element.getLocalName())
					&& "codingScheme".equals(element.getAttribute("name"))) {
				org.w3c.dom.NodeList values = element.getElementsByTagNameNS("*", "Value");
				if (values.getLength() == 0) {
					return false;
				}
				for (int v = 0; v < values.getLength(); v++) {
					if (!present(values.item(v).getTextContent())) {
						return false;
					}
				}
				return true;
			}
		}
		return false;
	}

	public static AssertionResultDto ok() {
		return AssertionResultDto.builder().output(true).build();
	}

	public static AssertionResultDto result(boolean output) {
		return AssertionResultDto.builder().output(output).build();
	}

	public static AssertionResultDto result(boolean output, Map<String, String> parameters) {
		return AssertionResultDto.builder().output(output).messageParameters(parameters).build();
	}
}
