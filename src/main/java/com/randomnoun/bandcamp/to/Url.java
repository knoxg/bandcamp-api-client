package com.randomnoun.bandcamp.to;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

/** An object encapsulating a track URL. 
 *
 * @author knoxg
 * @version $Id$
 */
public class Url {

	/** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

	/** the band's numeric id. */
	Long bandId;
	/** the album's numeric id. */
	Long albumId;
	/** the track's numeric id. */
	Long trackId;
	
	/**  Returns the band's numeric id
	 * @return the band's numeric id
	 */
	public Long getBandId() {
		return bandId;
	}
	/** Sets the band's numeric id
	 * @param bandId the band's numeric id
	 */
	public void setBandId(Long bandId) {
		this.bandId = bandId;
	}
	/**  Returns the album's numeric id
	 * @return the album's numeric id
	 */
	public Long getAlbumId() {
		return albumId;
	}
	/** Sets the album's numeric id
	 * @param albumId the album's numeric id
	 */
	public void setAlbumId(Long albumId) {
		this.albumId = albumId;
	}
	/**  Returns the track's numeric id
	 * @return the track's numeric id
	 */
	public Long getTrackId() {
		return trackId;
	}
	/** Sets the track's numeric id
	 * @param trackId the track's numeric id
	 */
	public void setTrackId(Long trackId) {
		this.trackId = trackId;
	}
	
}