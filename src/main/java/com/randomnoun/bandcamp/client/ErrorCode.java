package com.randomnoun.bandcamp.client;

public enum ErrorCode {
	UNKNOWN, 
	GENERAL_IO_EXCEPTION,
	GENERAL_PARSE_EXCEPTION,
	
	/** The supplied Bandcamp API key was rejected */
	INVALID_API_KEY,
	
	/** Bad API version */
	BAD_API_VERSION,
	
	/** error field included in response where error is set to false */
	INVALID_ERROR_STATUS,
	
}