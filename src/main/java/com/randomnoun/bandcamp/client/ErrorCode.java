package com.randomnoun.bandcamp.client;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

/** An ErrorCode returned by the Bandcamp API, as returned within the {@link BandcampException} class.
 * 
 * @author knoxg
 * @version $Id$
 */
public enum ErrorCode {

	UNKNOWN, 
	GENERAL_IO_EXCEPTION,
	GENERAL_PARSE_EXCEPTION,
	
	/** The supplied Bandcamp API key was rejected */
	INVALID_API_KEY,
	
	/** Bad API version */
	BAD_API_VERSION,
	
	/** error field included in response where error is set to false */
	INVALID_ERROR_STATUS;

    /** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

}