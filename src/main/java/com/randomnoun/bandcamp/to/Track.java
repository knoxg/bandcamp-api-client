package com.randomnoun.bandcamp.to;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

import java.util.Date;

/** An object encapsulating a track. 
 *
 * @author knoxg
 * @version $Id$
 */
public class Track {

    /** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

	/** the track's numeric id. */
	long id;
	/** the album's numeric id. */
	long albumId;
	/** the band's numeric id. */
	long bandId;
	/** the track's title. */
	String title;
	/** the track number on the album. */
	long number;
	/** the track's duration, in seconds (double). */
	double duration;
	/** the track's release date if it's different than the album's release date, expressed as an integer of epoch seconds. */
	Date releaseDate;
	/** 1 if the track is free, 2 if paid. */
	DownloadType downloadType;
	/** the relative URL of the track. Note that this is relative, as opposed to the album info URL that's absolute. This is a bug and will be fixed in future versions. */
	String url;
	/** the URL to the track's mp3-128 audio. */
	String streamingUrl;
	/** the track's lyrics, if any. */
	String lyrics;
	/** the track's 'about' text, if any. */
	String aboutText;
	/** the track's credits, if any. */
	String creditsText;
	/** URL to the track's art, 100'100, only present if it's different than the album's cover art. */
	String smallArtUrl;
	/** 350'350. */
	String largeArtUrl;
	/** the track's artist, if different than the album's artist. */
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
	/**  Returns the albumId
	 * @return the albumId
	 */
	public long getAlbumId() {
		return albumId;
	}
	/** Sets the albumId
	 * @param albumId the albumId to set
	 */
	public void setAlbumId(long albumId) {
		this.albumId = albumId;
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
	/**  Returns the number
	 * @return the number
	 */
	public long getNumber() {
		return number;
	}
	/** Sets the number
	 * @param number the number to set
	 */
	public void setNumber(long number) {
		this.number = number;
	}
	/**  Returns the duration
	 * @return the duration
	 */
	public double getDuration() {
		return duration;
	}
	/** Sets the duration
	 * @param duration the duration to set
	 */
	public void setDuration(double duration) {
		this.duration = duration;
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
	/**  Returns the streamingUrl
	 * @return the streamingUrl
	 */
	public String getStreamingUrl() {
		return streamingUrl;
	}
	/** Sets the streamingUrl
	 * @param streamingUrl the streamingUrl to set
	 */
	public void setStreamingUrl(String streamingUrl) {
		this.streamingUrl = streamingUrl;
	}
	/**  Returns the lyrics
	 * @return the lyrics
	 */
	public String getLyrics() {
		return lyrics;
	}
	/** Sets the lyrics
	 * @param lyrics the lyrics to set
	 */
	public void setLyrics(String lyrics) {
		this.lyrics = lyrics;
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