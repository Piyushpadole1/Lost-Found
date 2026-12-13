package com.piyush.exception;

public class ClaimNotFoundException extends RuntimeException {

	public ClaimNotFoundException(String message) {
		super(message);
	}
}
