package br.com.andressalocatelli.aula.services.exceptions;

public class EntityNotFoundException extends CustomException {
	private static final long serialVersionUID = 1L;

	public EntityNotFoundException(String msg) {
		super(msg);
	}


}
