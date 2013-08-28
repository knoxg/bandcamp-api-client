package com.randomnoun.bandcamp.client;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

import java.io.IOException;
import java.text.ParseException;

/** A typed exception that my be thrown by any of the data retrieval methods of the 
 * {@link BandcampClient} class.  
 *
 * <p>This class will preserve the errorcode and message returned by the Bandcamp API. 
 *
 * @author knoxg
 * @version $Id$
 */
public class BandcampException extends Exception {

    /** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";
	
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