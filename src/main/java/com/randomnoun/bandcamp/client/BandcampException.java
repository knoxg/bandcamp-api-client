package com.randomnoun.bandcamp.client;

import java.io.IOException;
import java.text.ParseException;

public class BandcampException extends Exception {
	private ErrorCode errorCode;
	
	public BandcampException(String message) {
		super(message);
		if (message.equals("Invalid or missing apikey")) { errorCode = ErrorCode.INVALID_API_KEY; }
		else if (message.startsWith("bad api version")) { errorCode = ErrorCode.BAD_API_VERSION; }
		else { errorCode = ErrorCode.UNKNOWN; }
	}
	
	public BandcampException(String message, ErrorCode errorCode) {
		super(message);
		this.errorCode = errorCode;
	}
	
	public BandcampException(String message, ErrorCode errorCode, Throwable cause) {
		super(message, cause);
		this.errorCode = errorCode;
	}
	
	public BandcampException(String message, Throwable cause) {
		super(message, cause);
		if (cause instanceof IOException) { errorCode = ErrorCode.GENERAL_IO_EXCEPTION; }
		else if (cause instanceof ParseException) { errorCode = ErrorCode.GENERAL_PARSE_EXCEPTION; }
		else { errorCode = ErrorCode.UNKNOWN; }
	}
	
	public ErrorCode getErrorCode() { 
		return errorCode;
	}
	
}