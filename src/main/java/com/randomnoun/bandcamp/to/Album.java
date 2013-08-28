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
	/** the album's release date, expressed as an integer of epoch seconds. */
	Date releaseDate;
	/** 1 if the album is free, 2 if paid. */
	DownloadType downloadType;
	/** the album's URL. */
	String url;
	/** array of tracks, the info for each track is the same as you get from the track/info function. */
	List<Track> tracks;
	/** the album's 'about' text, if any. */
	String aboutText;
	/** the album's credits, if any. */
	String creditsText;
	/** URL to the album's cover art, 100'100, if any.  */
	String smallArtUrl;
	/** 350'350. */
	String largeArtUrl;
	/** the album's artist, if different than the band's name. */
	String artist;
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
	/**  Returns the bandId
	 * @return the bandId
	 */
	public long getBandId() {
		return bandId;
	}
	/** Sets the bandId
	 * @param bandId the bandId to set
	 */
	public void setBandId(long bandId) {
		this.bandId = bandId;
	}
	/**  Returns the title
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}
	/** Sets the title
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**  Returns the releaseDate
	 * @return the releaseDate
	 */
	public Date getReleaseDate() {
		return releaseDate;
	}
	/** Sets the releaseDate
	 * @param releaseDate the releaseDate to set
	 */
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}
	/**  Returns the downloadType
	 * @return the downloadType
	 */
	public DownloadType getDownloadType() {
		return downloadType;
	}
	/** Sets the downloadType
	 * @param downloadType the downloadType to set
	 */
	public void setDownloadType(DownloadType downloadType) {
		this.downloadType = downloadType;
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
	/**  Returns the aboutText
	 * @return the aboutText
	 */
	public String getAboutText() {
		return aboutText;
	}
	/** Sets the aboutText
	 * @param aboutText the aboutText to set
	 */
	public void setAboutText(String aboutText) {
		this.aboutText = aboutText;
	}
	/**  Returns the creditsText
	 * @return the creditsText
	 */
	public String getCreditsText() {
		return creditsText;
	}
	/** Sets the creditsText
	 * @param creditsText the creditsText to set
	 */
	public void setCreditsText(String creditsText) {
		this.creditsText = creditsText;
	}
	/**  Returns the smallArtUrl
	 * @return the smallArtUrl
	 */
	public String getSmallArtUrl() {
		return smallArtUrl;
	}
	/** Sets the smallArtUrl
	 * @param smallArtUrl the smallArtUrl to set
	 */
	public void setSmallArtUrl(String smallArtUrl) {
		this.smallArtUrl = smallArtUrl;
	}
	/**  Returns the largeArtUrl
	 * @return the largeArtUrl
	 */
	public String getLargeArtUrl() {
		return largeArtUrl;
	}
	/** Sets the largeArtUrl
	 * @param largeArtUrl the largeArtUrl to set
	 */
	public void setLargeArtUrl(String largeArtUrl) {
		this.largeArtUrl = largeArtUrl;
	}
	/**  Returns the artist
	 * @return the artist
	 */
	public String getArtist() {
		return artist;
	}
	/** Sets the artist
	 * @param artist the artist to set
	 */
	public void setArtist(String artist) {
		this.artist = artist;
	}
}