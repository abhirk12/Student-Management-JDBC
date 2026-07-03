package com.jdbc.custom_exception;

public class DatabaseConnectionException extends StudentException {
	
	public DatabaseConnectionException(String message) {
        super(message);
    }

}
