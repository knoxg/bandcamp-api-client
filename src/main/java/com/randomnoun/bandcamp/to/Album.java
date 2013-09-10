package com.randomnoun.bandcamp.to;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

import java.util.Date;
import java.util.List;

/** An object encapsulating an album. 
 *
 * @author knoxg
 * @version $Id$
 */
public class Album {
    /** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

    /** the album's numeric id.  */
	long id;
	/** the band's numeric id.  */
	long bandId;
	/** the album's title. */
	String title;
	/** the album's release date */
	Date releaseDate;
	/** whether the album download is free or paid */
	DownloadType downloadType;
	/** the album's URL. */
	String url;
	/** List of tracks, the info for each track is the same as you get from the track/info function. */
	List<Track> tracks;
	/** the album's 'about' text, if any. */
	String aboutText;
	/** the album's credits, if any. */
	String creditsText;
	/** URL to the album's cover art, 100x100, if any. */
	String smallArtUrl;
	/** URL to the album's cover art, 350x350, if any. */
	String largeArtUrl;
	/** the album's artist, if different than the band's name. */
	String artist;
	
	/**  Returns the album's numeric id
	 * @return the album's numeric id
	 */
	public long getId() {
		return id;
	}
	/** Sets the album's numeric id
	 * @param id the album's numeric id to set
	 */
	public void setId(long id) {
		this.id = id;
	}
	/**  Returns the band's numeric id
	 * @return the band's numeric id
	 */
	public long getBandId() {
		return bandId;
	}
	/** Sets the band's numeric id
	 * @param bandId the band's numeric id
	 */
	public void setBandId(long bandId) {
		this.bandId = bandId;
	}
	/**  Returns the album's title
	 * @return the album's title
	 */
	public String getTitle() {
		return title;
	}
	/** Sets the album's title
	 * @param title the album's title
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**  Returns the album's release date
	 * @return the album's release date
	 */
	public Date getReleaseDate() {
		return releaseDate;
	}
	/** Sets the album's release date
	 * @param releaseDate the album's release date
	 */
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}
	/**  Returns whether the album download is free or paid
	 * @return a DownloadType enum
	 */
	public DownloadType getDownloadType() {
		return downloadType;
	}
	/** Sets whether the album download is free or paid
	 * @param downloadType a DownloadType enum
	 */
	public void setDownloadType(DownloadType downloadType) {
		this.downloadType = downloadType;
	}
	/**  Returns the album's URL
	 * @return the album's URL
	 */
	public String getUrl() {
		return url;
	}
	/** Sets the album's URL
	 * @param url the album's URL
	 */
	public void setUrl(String url) {
		this.url = url;
	}
	/**  Returns the tracks
	 * @return the tracks
	 */
	public List<Track> getTracks() {
		return tracks;
	}
	/** Sets the tracks
	 * @param tracks the tracks to set
	 */
	public void setTracks(List<Track> tracks) {
		this.tracks = tracks;
	}
	/**  Returns the album's 'about' text, if any
	 * @return the album's 'about' text, if any
	 */
	public String getAboutText() {
		return aboutText;
	}
	/** Sets the album's 'about' text, if any
	 * @param aboutText album's 'about' text, if any
	 */
	public void setAboutText(String aboutText) {
		this.aboutText = aboutText;
	}
	/**  Returns the album's credits, if any
	 * @return the album's credits, if any
	 */
	public String getCreditsText() {
		return creditsText;
	}
	/** Sets the album's credits, if any
	 * @param creditsText the album's credits, if any
	 */
	public void setCreditsText(String creditsText) {
		this.creditsText = creditsText;
	}
	/**  Returns the URL to the album's cover art, 100x100, if any
	 * @return the URL to the album's cover art, 100x100, if any
	 */
	public String getSmallArtUrl() {
		return smallArtUrl;
	}
	/** Sets the URL to the album's cover art, 100x100, if any
	 * @param smallArtUrl the URL to the album's cover art, 100x100, if any
	 */
	public void setSmallArtUrl(String smallArtUrl) {
		this.smallArtUrl = smallArtUrl;
	}
	/**  Returns the URL to the album's cover art, 350x350, if any
	 * @return the URL to the album's cover art, 350x350, if any
	 */
	public String getLargeArtUrl() {
		return largeArtUrl;
	}
	/** Sets the URL to the album's cover art, 350x350, if any
	 * @param largeArtUrl the URL to the album's cover art, 350x350, if any
	 */
	public void setLargeArtUrl(String largeArtUrl) {
		this.largeArtUrl = largeArtUrl;
	}
	/**  Returns the album's artist, if different than the band's name
	 * @return the album's artist, if different than the band's name
	 */
	public String getArtist() {
		return artist;
	}
	/** Sets the album's artist, if different than the band's name
	 * @param artist the album's artist, if different than the band's name
	 */
	public void setArtist(String artist) {
		this.artist = artist;
	}
}