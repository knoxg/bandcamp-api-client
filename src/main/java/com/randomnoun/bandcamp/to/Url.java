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
	/**  Returns the bandId
	 * @return the bandId
	 */
	public Long getBandId() {
		return bandId;
	}
	/** Sets the bandId
	 * @param bandId the bandId to set
	 */
	public void setBandId(Long bandId) {
		this.bandId = bandId;
	}
	/**  Returns the albumId
	 * @return the albumId
	 */
	public Long getAlbumId() {
		return albumId;
	}
	/** Sets the albumId
	 * @param albumId the albumId to set
	 */
	public void setAlbumId(Long albumId) {
		this.albumId = albumId;
	}
	/**  Returns the trackId
	 * @return the trackId
	 */
	public Long getTrackId() {
		return trackId;
	}
	/** Sets the trackId
	 * @param trackId the trackId to set
	 */
	public void setTrackId(Long trackId) {
		this.trackId = trackId;
	}
	
}