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
	/** the band's name. This may not be unique, especially if the band is 
	 * <a href="http://api.bandcamp.com/api/band/3/search?key=vatnajokull&name=none&debug">shy about their name</a>. */
	String name;
	/** the band's subdomain. This will be unique across all the bands. */
	String subdomain;
	/** the band's home page. */
	String url;
	/** the band's alternate home page, not on Bandcamp. */
	String offsiteUrl;
	
	/**  Returns the numeric id of the band
	 * @return the numeric id of the band
	 */
	public long getId() {
		return id;
	}
	/** Sets the numeric id of the band
	 * @param id the numeric id of the band
	 */
	public void setId(long id) {
		this.id = id;
	}
	/**  Returns the band's name
	 * @return the band's name
	 */
	public String getName() {
		return name;
	}
	/** Sets the band's name
	 * @param name the the band's name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**  Returns the band's subdomain. This will be unique across all the bands
	 * @return the band's subdomain. 
	 */
	public String getSubdomain() {
		return subdomain;
	}
	/** Sets the band's subdomain. This will be unique across all the bands
	 * @param subdomain the the band's subdomain. 
	 */
	public void setSubdomain(String subdomain) {
		this.subdomain = subdomain;
	}
	/**  Returns the band's home page
	 * @return the band's home page
	 */
	public String getUrl() {
		return url;
	}
	/** Sets the band's home page
	 * @param url the band's home page
	 */
	public void setUrl(String url) {
		this.url = url;
	}
	/**  Returns the band's alternate home page, not on Bandcamp
	 * @return the band's alternate home page, not on Bandcamp
	 */
	public String getOffsiteUrl() {
		return offsiteUrl;
	}
	/** Sets the band's alternate home page, not on Bandcamp
	 * @param offsiteUrl the band's alternate home page
	 */
	public void setOffsiteUrl(String offsiteUrl) {
		this.offsiteUrl = offsiteUrl;
	}
}