package br.com.andressalocatelli.aula.resource.exceptions;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.andressalocatelli.aula.services.exceptions.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;

@ControllerAdvice
public class ResourceExceptionHandler {
	
	private static final Map<Class<? extends Exception>, HttpStatus> STATUS_MAP = Map.of(
			EntityNotFoundException.class, HttpStatus.NOT_FOUND,
			DataIntegrityViolationException.class, HttpStatus.UNPROCESSABLE_ENTITY
	);
	
	private static final Map<Class<? extends Exception>, String> ERROR_MAP = Map.of(
			EntityNotFoundException.class, "Resource not found",
		    DataIntegrityViolationException.class, "Data integrity violation"
	);
	
	private StandardError buildError(Exception e, HttpServletRequest request) {
	    HttpStatus status = STATUS_MAP.getOrDefault(e.getClass(), HttpStatus.INTERNAL_SERVER_ERROR);
	    String error = ERROR_MAP.getOrDefault(e.getClass(), "Unexpected error");

	    StandardError err = new StandardError();
	    err.setTimestamp(Instant.now());
	    err.setError(error);
	    err.setStatus(status.value());
	    err.setMessage(e.getMessage());
	    err.setPath(request.getRequestURI());
	    return err;
	}

	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<StandardError> entityNotFound(EntityNotFoundException e, HttpServletRequest request) {
		StandardError err = buildError(e, request);
		return ResponseEntity.status(err.getStatus()).body(err);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<StandardError> entityUnique(DataIntegrityViolationException e, HttpServletRequest request) {
		StandardError err = buildError(e, request);
		return ResponseEntity.status(err.getStatus()).body(err);
	}
	
}
