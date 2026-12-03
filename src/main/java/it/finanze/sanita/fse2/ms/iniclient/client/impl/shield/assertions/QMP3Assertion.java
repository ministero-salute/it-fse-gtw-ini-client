package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.List;
import java.util.Map;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;

/**
 * QMP3 - Missing $XDSDocumentEntryPatientId
 * <p>
 * Per la FindDocuments il parametro {@code $XDSDocumentEntryPatientId} è obbligatorio e deve essere valorizzato.
 */
@Component
public class QMP3Assertion extends AbstractShieldQueryAssertion {

    public QMP3Assertion(XPathUtility xPathUtility) {
        super(xPathUtility);
    }

    @Override
    protected AssertionResultDto evaluateQuery(SOAPPart document) throws XPathExpressionException {
        if (!FIND_DOCUMENTS.equals(queryId(document))) {
            return ShieldChecks.ok();
        }
        return ShieldChecks.result(valued(slots(document).get("$XDSDocumentEntryPatientId")));
    }
}
