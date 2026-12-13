package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.xml.soap.SOAPPart;
import javax.xml.xpath.XPathExpressionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.EnvelopeXPathEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldException;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.XDSFaultEnum;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ShieldAssertionEngine {

	@Autowired
    private ApplicationContext applicationContext;

	@Autowired
	private XPathUtility xPathUtility;

    /**
     * Read-only checks shared by previews and the outbound SOAP handler.
     * <ol>
     * <li>legge la {@code wsa:Action} del documento;</li>
     * <li>la mappa sul tipo di richiesta ({@link ShieldOperationEnum});</li>
     * <li>valuta, nell'ordine di {@link XDSFaultEnum}, solo le regole il cui insieme di operazioni contiene quel tipo.</li>
     * </ol>
     * Se l'Action è assente o non riconosciuta si valutano solo le regole che si applicano a ogni tipo di richiesta
     * (header SAML).
     */
    public void validate(SOAPPart document) {
        for (XDSFaultEnum fault : rulesFor(document)) {
            evaluate(document, fault);
        }
    }

    /**
     * Regole che {@link #validate(SOAPPart)} valuta sul documento.
     */
    public List<XDSFaultEnum> rulesFor(SOAPPart document) {
        Optional<ShieldOperationEnum> operation = operationOf(document);
        if (operation.isPresent()) {
            return rulesFor(operation.get());
        }
        log.warn("SHIELD: wsa:Action assente o non riconosciuta, vengono valutate solo le regole comuni a ogni richiesta");
        List<XDSFaultEnum> rules = new ArrayList<>();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (fault.getOperations().containsAll(Arrays.asList(ShieldOperationEnum.values()))) {
                rules.add(fault);
            }
        }
        return Collections.unmodifiableList(rules);
    }

    /**
     * Regole valutate sul tipo di richiesta indicato, nell'ordine di {@link XDSFaultEnum}.
     */
    public List<XDSFaultEnum> rulesFor(ShieldOperationEnum operation) {
        List<XDSFaultEnum> rules = new ArrayList<>();
        for (XDSFaultEnum fault : XDSFaultEnum.values()) {
            if (fault.appliesTo(operation)) {
                rules.add(fault);
            }
        }
        return Collections.unmodifiableList(rules);
    }

    /**
     * Tipo di richiesta ricavato dalla {@code wsa:Action} del documento.
     */
    public Optional<ShieldOperationEnum> operationOf(SOAPPart document) {
        try {
            return ShieldOperationEnum.fromAction(xPathUtility.extract(document, EnvelopeXPathEnum.SHIELD_WSA_ACTION));
        } catch (XPathExpressionException e) {
            log.error("SHIELD MALFUNCTION", e);
            throw new RuntimeException("Shield malfunction", e);
        }
    }

    public void evaluate(SOAPPart document, XDSFaultEnum fault) {
	    try {
	        String message = null;
	    	AssertionResultDto result = applicationContext.getBean(fault.getAssertion()).evaluate(document);
	    	if (result.getOutput()!=null && !result.getOutput()) {
	            message = fault.getMessage();
	            if (result.getMessageParameters()!=null) {
		            for (Map.Entry<String, String> entry : result.getMessageParameters().entrySet()) {
		                message = message.replace(
		                        entry.getKey(),
		                        entry.getValue()
		                );
		            }
	            }
	            throw new ShieldException(fault, message);
	    	}
		} catch (ShieldException e) {
		    log.warn("SHIELD ACTIVATED: {}", e.getFault() + ":" + e.getMessage());
		    throw e;
		} catch (Exception e) {
		    log.error("SHIELD MALFUNCTION", e);
		    throw new RuntimeException("Shield malfunction", e);
		}
    }
}
