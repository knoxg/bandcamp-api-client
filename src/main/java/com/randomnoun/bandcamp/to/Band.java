package com.randomnoun.bandcamp.to;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

/** An object encapsulating a band. 
 *
 * @author knoxg
 * @version $Id$
 */
public class Band {
    
	/** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

    /** the numeric id of the band. */
	long id;
	/** the band's name. This may not be unique, especially if the band is shy about their name. */
	String name;
	/** the band's subdomain. This will be unique across all the bands. */
	String subdomain;
	/** the band's home page. */
	String url;
	/** the band's alternate home page, not on Bandcamp. */
	String offsiteUrl;
	/**  Returns the id
	 * @return the id
	 */
	public long getId() {
		return id;
	}
	/** Sets the id
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}
	/**  Returns the name
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/** Sets the name
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**  Returns the subdomain
	 * @return the subdomain
	 */
	public String getSubdomain() {
		return subdomain;
	}
	/** Sets the subdomain
	 * @param subdomain the subdomain to set
	 */
	public void setSubdomain(String subdomain) {
		this.subdomain = subdomain;
	}
	/**  Returns the url
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}
	/** Sets the url
	 * @param url the url to set
	 */
	public void setUrl(String url) {
		this.url = url;
	}
	/**  Returns the offsiteUrl
	 * @return the offsiteUrl
	 */
	public String getOffsiteUrl() {
		return offsiteUrl;
	}
	/** Sets the offsiteUrl
	 * @param offsiteUrl the offsiteUrl to set
	 */
	public void setOffsiteUrl(String offsiteUrl) {
		this.offsiteUrl = offsiteUrl;
	}
}