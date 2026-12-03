package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.config.Constants;

/**
 * Base delle assertion sulle query ITI-18 (RegistryStoredQuery).
 * <p>
 * La regola viene valutata solo se {@code wsa:Action} è {@code urn:ihe:iti:2007:RegistryStoredQuery}: sugli altri
 * messaggi (registrazione, aggiornamento, cancellazione) passa sempre.
 */
public abstract class AbstractShieldQueryAssertion extends AbstractShieldAssertion {

	public static final String FIND_DOCUMENTS = "urn:uuid:14d4debf-8f97-4251-9a74-a90016b0af0d";
	public static final String GET_DOCUMENTS = "urn:uuid:5c4f972b-d56b-40ac-a5fc-c8ca9b40b9d4";
	public static final String FIND_DOCUMENTS_BY_REFERENCE_ID = "urn:uuid:12941a89-e02e-4be5-967c-ce4bfc8fe492";

	/** Stored query ammesse. */
	public static final Set<String> STORED_QUERIES = Set.of(FIND_DOCUMENTS, GET_DOCUMENTS, FIND_DOCUMENTS_BY_REFERENCE_ID);

	/** Stati ammessi per {@code $XDSDocumentEntryStatus}. */
	public static final Set<String> STATUS = Set.of(
			"urn:oasis:names:tc:ebxml-regrep:StatusType:Approved",
			"urn:oasis:names:tc:ebxml-regrep:StatusType:Deprecated",
			"urn:oasis:names:tc:ebxml-regrep:StatusType:Submitted");

	/** Schemi di classificazione e identificazione XDS (DocumentEntry, SubmissionSet, Folder). */
	public static final Set<String> KNOWN_SCHEMES = Set.of(
			"urn:uuid:7edca82f-054d-47f2-a032-9b2a5b5186c1", // DocumentEntry (stable)
			"urn:uuid:34268e47-fdf5-41a6-ba33-82133c465248", // DocumentEntry (on-demand)
			"urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d", // DocumentEntry.author
			"urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a", // DocumentEntry.classCode
			"urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f", // DocumentEntry.confidentialityCode
			"urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4", // DocumentEntry.eventCodeList
			"urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d", // DocumentEntry.formatCode
			"urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1", // DocumentEntry.healthcareFacilityTypeCode
			"urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead", // DocumentEntry.practiceSettingCode
			"urn:uuid:f0306f51-975f-434e-a61c-c59651d33983", // DocumentEntry.typeCode
			"urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427", // DocumentEntry.patientId
			"urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab", // DocumentEntry.uniqueId
			"urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd", // SubmissionSet
			"urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d", // SubmissionSet.author
			"urn:uuid:aa543740-bdda-424e-8c96-df4873be8500", // SubmissionSet.contentTypeCode
			"urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446", // SubmissionSet.patientId
			"urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832", // SubmissionSet.sourceId
			"urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8", // SubmissionSet.uniqueId
			"urn:uuid:d9d542f3-6cc4-48b6-8870-ea235fbc94c2", // Folder
			"urn:uuid:1ba97051-7806-41a8-a48b-8fce7af683c5", // Folder.codeList
			"urn:uuid:f64ffdf0-4b97-4e06-b79f-a52b38ec2f8a", // Folder.patientId
			"urn:uuid:75df8f67-9973-4fbe-a900-df66cefecc5a"); // Folder.uniqueId

	/** typeCode nel formato delle query: {@code CODICE^^2.16.840.1.113883.6.1}. */
	private static final java.util.regex.Pattern QUERY_TYPE_CODE = java.util.regex.Pattern.compile("^([0-9]+-[0-9])\\^\\^2\\.16\\.840\\.1\\.113883\\.6\\.1$");

	protected final XPathUtility xPathUtility;

	protected AbstractShieldQueryAssertion(XPathUtility xPathUtility) {
		this.xPathUtility = xPathUtility;
	}

	@Override
	public final AssertionResultDto evaluate(SOAPPart document) throws XPathExpressionException {
		String action = xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_WSA_ACTION);
		if (!Constants.IniClientConstants.REGISTRY_STORED_QUERY_ACTION.equals(action)) {
			return ShieldChecks.ok();
		}
		return evaluateQuery(document);
	}

	/** Valutazione della regola su un messaggio di query. */
	protected abstract AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException;

	/** Id della stored query ({@code AdhocQuery/@id}). */
	protected String queryId(SOAPPart document) throws XPathExpressionException {
		return xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_ID);
	}

	/** Nome dello slot -> valori (trimmati) di tutti gli Slot dell'AdhocQuery, nell'ordine del documento. */
	protected Map<String, List<String>> slots(SOAPPart document) throws XPathExpressionException {
		Map<String, List<String>> out = new LinkedHashMap<>();
		NodeList nodes = xPathUtility.extractNodes(document, EnvelopeXPathEnum.SHIELD_ADHOC_QUERY_SLOTS);
		for (int i = 0; nodes != null && i < nodes.getLength(); i++) {
			Element slot = (Element) nodes.item(i);
			List<String> values = out.computeIfAbsent(slot.getAttribute("name").trim(), k -> new ArrayList<>());
			NodeList valueNodes = slot.getElementsByTagNameNS("*", "Value");
			for (int j = 0; j < valueNodes.getLength(); j++) {
				String value = valueNodes.item(j).getTextContent();
				values.add(value == null ? "" : value.trim());
			}
		}
		return out;
	}

	/**
	 * Elementi di un valore di slot nella sintassi delle stored query: lista {@code ('a','b')}, stringa singola
	 * {@code 'a'} oppure numero (es. le date). Restituisce {@code null} se il formato non è valido o il valore è vuoto.
	 */
	public static List<String> items(String value) {
		if (!ShieldChecks.present(value)) {
			return null;
		}
		String v = value.trim();
		if (v.matches("^-?\\d+$")) {
			return List.of(v);
		}
		boolean list = v.startsWith("(") && v.endsWith(")");
		String inner = list ? v.substring(1, v.length() - 1).trim() : v;
		List<String> out = new ArrayList<>();
		int i = 0;
		while (i < inner.length()) {
			if (inner.charAt(i) != '\'') {
				return null;
			}
			int end = inner.indexOf('\'', i + 1);
			if (end < 0) {
				return null;
			}
			out.add(inner.substring(i + 1, end));
			i = end + 1;
			while (i < inner.length() && Character.isWhitespace(inner.charAt(i))) {
				i++;
			}
			if (i < inner.length()) {
				if (!list || inner.charAt(i) != ',') {
					return null;
				}
				i++;
				while (i < inner.length() && Character.isWhitespace(inner.charAt(i))) {
					i++;
				}
				if (i == inner.length()) {
					return null;
				}
			}
		}
		return out.isEmpty() ? null : out;
	}

	/** Tutti gli elementi dei valori di uno slot, {@code null} se almeno un valore non è nel formato previsto. */
	public static List<String> allItems(List<String> values) {
		List<String> out = new ArrayList<>();
		for (String value : values) {
			List<String> items = items(value);
			if (items == null) {
				return null;
			}
			out.addAll(items);
		}
		return out;
	}

	/** {@code true} se lo slot esiste, ha almeno un valore e nessun valore è vuoto. */
	public static boolean valued(List<String> values) {
		if (values == null || values.isEmpty()) {
			return false;
		}
		for (String value : values) {
			if (!ShieldChecks.present(value)) {
				return false;
			}
		}
		return true;
	}

	/** Codice LOINC di un typeCode {@code CODICE^^2.16.840.1.113883.6.1} ammesso, {@code null} se non valido. */
	public static String typeCode(String item) {
		java.util.regex.Matcher matcher = QUERY_TYPE_CODE.matcher(item == null ? "" : item.trim());
		return matcher.matches() && ShieldValueSets.DOCUMENT_TYPE_CODES.contains(matcher.group(1)) ? matcher.group(1) : null;
	}

	/**
	 * Data XDS con precisione variabile ({@code YYYY[MM[DD[hh[mm[ss]]]]]}), completata ai valori minimi.
	 * Restituisce {@code null} se non è valida.
	 */
	public static LocalDateTime parseQueryDate(String value) {
		if (value == null || !value.matches("^\\d{4}(\\d{2}){0,5}$")) {
			return null;
		}
		return ShieldChecks.parseDtm(value + "0101000000".substring(value.length() - 4));
	}
}
