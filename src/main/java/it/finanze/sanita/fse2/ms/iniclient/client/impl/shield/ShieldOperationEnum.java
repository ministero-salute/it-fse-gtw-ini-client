package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield;

import java.util.Optional;

import it.finanze.sanita.fse2.ms.iniclient.config.Constants;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Tipo di richiesta verso INI, ricavato dalla {@code wsa:Action} dell'header SOAP.
 * <p>
 * Ogni regola di {@link XDSFaultEnum} dichiara l'insieme dei tipi di richiesta su cui viene valutata.
 */
@Getter
@RequiredArgsConstructor
public enum ShieldOperationEnum {

	/** Pubblicazione, sostituzione e aggiornamento metadati via ITI-41 ({@code sendUpdateData}). */
	REGISTER(Constants.IniClientConstants.REGISTER_DOCUMENT_SETB_ACTION),
	/** Aggiornamento metadati ITI-57 (update V2). */
	UPDATE(Constants.IniClientConstants.UPDATE_SETB_ACTION),
	/** Ricerca ITI-18. */
	QUERY(Constants.IniClientConstants.REGISTRY_STORED_QUERY_ACTION),
	/** Cancellazione ITI-62. */
	DELETE(Constants.IniClientConstants.DELETE_DOCUMENT_ACTION);

	private final String action;

	/**
	 * Tipo di richiesta corrispondente alla {@code wsa:Action}; vuoto se l'Action è assente o non riconosciuta.
	 */
	public static Optional<ShieldOperationEnum> fromAction(String action) {
		if (action == null || action.isBlank()) {
			return Optional.empty();
		}
		String value = action.trim();
		for (ShieldOperationEnum operation : values()) {
			if (operation.getAction().equals(value)) {
				return Optional.of(operation);
			}
		}
		return Optional.empty();
	}
}
