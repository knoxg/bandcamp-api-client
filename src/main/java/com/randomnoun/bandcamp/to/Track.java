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
	/** the track's release date if it's different than the album's release date. */
	Date releaseDate;
	/** whether the track download is free or paid */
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
	/** URL to the track's art, 100x100, only present if it's different than the album's cover art. */
	String smallArtUrl;
	/** URL to the track's art, 350x350. */
	String largeArtUrl;
	/** the track's artist, if different than the album's artist. */
	String artist;
	
	/**  Returns the track's numeric id
	 * @return the track's numeric id
	 */
	public long getId() {
		return id;
	}
	/** Sets the track's numeric id
	 * @param id the track's numeric id
	 */
	public void setId(long id) {
		this.id = id;
	}
	/**  Returns the album's numeric id
	 * @return the album's numeric id
	 */
	public long getAlbumId() {
		return albumId;
	}
	/** Sets the album's numeric id
	 * @param albumId the album's numeric id
	 */
	public void setAlbumId(long albumId) {
		this.albumId = albumId;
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
	/**  Returns the track's title
	 * @return the track's title
	 */
	public String getTitle() {
		return title;
	}
	/** Sets the track's title
	 * @param title the track's title
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**  Returns the track number on the album
	 * @return the track number on the album
	 */
	public long getNumber() {
		return number;
	}
	/** Sets the track number on the album
	 * @param number the track number on the album
	 */
	public void setNumber(long number) {
		this.number = number;
	}
	/**  Returns the track's duration, in seconds
	 * @return the track's duration, in seconds
	 */
	public double getDuration() {
		return duration;
	}
	/** Sets the track's duration, in seconds
	 * @param duration the track's duration, in seconds
	 */
	public void setDuration(double duration) {
		this.duration = duration;
	}
	/**  Returns the track's release date if it's different than the album's release date
	 * @return the track's release date if it's different than the album's release date
	 */
	public Date getReleaseDate() {
		return releaseDate;
	}
	/** Sets the track's release date if it's different than the album's release date
	 * @param releaseDate the track's release date if it's different than the album's release date
	 */
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}
	/**  Returns whether the track download is free or paid
	 * @return a DownloadType enum
	 */
	public DownloadType getDownloadType() {
		return downloadType;
	}
	/** Sets whether the track download is free or paid
	 * @param downloadType a DownloadType enum
	 */
	public void setDownloadType(DownloadType downloadType) {
		this.downloadType = downloadType;
	}
	/**  Returns the relative URL of the track. Note that this is relative, as opposed to the 
	 * album info URL that's absolute. This is a bug and will be fixed in future versions
	 * @return the relative URL of the track
	 */
	public String getUrl() {
		return url;
	}
	/** Sets the relative URL of the track. Note that this is relative, as opposed to the 
	 * album info URL that's absolute. This is a bug and will be fixed in future versions
	 * @param url the relative URL of the track. 
	 */
	public void setUrl(String url) {
		this.url = url;
	}
	/**  Returns the URL to the track's mp3-128 audio
	 * @return the URL to the track's mp3-128 audio
	 */
	public String getStreamingUrl() {
		return streamingUrl;
	}
	/** Sets the URL to the track's mp3-128 audio
	 * @param streamingUrl the URL to the track's mp3-128 audio
	 */
	public void setStreamingUrl(String streamingUrl) {
		this.streamingUrl = streamingUrl;
	}
	/**  Returns the track's lyrics, if any
	 * @return the track's lyrics, if any
	 */
	public String getLyrics() {
		return lyrics;
	}
	/** Sets the track's lyrics, if any
	 * @param lyrics the track's lyrics, if any
	 */
	public void setLyrics(String lyrics) {
		this.lyrics = lyrics;
	}
	/**  Returns the track's 'about' text, if any
	 * @return the track's 'about' text, if any
	 */
	public String getAboutText() {
		return aboutText;
	}
	/** Sets the track's 'about' text, if any
	 * @param aboutText the track's 'about' text, if any
	 */
	public void setAboutText(String aboutText) {
		this.aboutText = aboutText;
	}
	/**  Returns the track's credits, if any
	 * @return the track's credits, if any
	 */
	public String getCreditsText() {
		return creditsText;
	}
	/** Sets the track's credits, if any
	 * @param creditsText the creditsText to set
	 */
	public void setCreditsText(String creditsText) {
		this.creditsText = creditsText;
	}
	/**  Returns the URL to the track's art, 100x100, only present if it's different than the album's cover art
	 * @return the URL to the track's art
	 */
	public String getSmallArtUrl() {
		return smallArtUrl;
	}
	/** Sets the URL to the track's art, 100x100, only present if it's different than the album's cover art
	 * @param smallArtUrl the URL to the track's art
	 */
	public void setSmallArtUrl(String smallArtUrl) {
		this.smallArtUrl = smallArtUrl;
	}
	/**  Returns the URL to the track's art, 350x350
	 * @return the URL to the track's art, 350x350
	 */
	public String getLargeArtUrl() {
		return largeArtUrl;
	}
	/** Sets the URL to the track's art, 350x350
	 * @param largeArtUrl the URL to the track's art, 350x350
	 */
	public void setLargeArtUrl(String largeArtUrl) {
		this.largeArtUrl = largeArtUrl;
	}
	/**  Returns the track's artist, if different than the album's artist
	 * @return the track's artist, if different than the album's artist
	 */
	public String getArtist() {
		return artist;
	}
	/** Sets the track's artist, if different than the album's artist
	 * @param artist track's artist, if different than the album's artist
	 */
	public void setArtist(String artist) {
		this.artist = artist;
	}
}