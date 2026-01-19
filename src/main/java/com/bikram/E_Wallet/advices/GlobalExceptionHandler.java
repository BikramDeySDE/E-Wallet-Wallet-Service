package com.bikram.E_Wallet.advices;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bikram.E_Wallet.exceptions.ApplicationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(exception = ApplicationException.class)
	public String handleAPplicationException(ApplicationException ex){
		return ex.getMessage();
	}
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(exception = Exception.class)
	public String handleException(Exception ex) {
		return ex.getMessage();
	}
	
}
