package com.randomnoun.bandcamp.client;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/** A client for the bandcamp API.
 * 
 * <p>Modules supported by this client (eventually):
 * 
 * <table>
 * <tr><th>Module</th><th>Version<th><th>Requests</th></tr>
 * <tr><td>Band</td><td>3</td><td>search (single name), 
 *   discography (single bandId), 
 *   info (single bandId)</tr>
 * <tr><td>Album</td><td>3</td><td>info</td></tr>
 * <tr><td>Track</td><td>3</td><td>info</td></tr>
 * <tr><td>URL</td><td>3</td><td>info</td></tr>
 * </table>
 * 
 * @author knoxg
 * @version $Revision$
 * @see http://bandcamp.com/developer
 */
public class BandcampClient {

	private String apiKey;
	//private long resultPageSize = 50;
	HttpClient httpClient; // @TODO allow this to use a WebClient later

	public static class BandcampException extends Exception {
		public static enum ErrorCode {
			UNKNOWN, 
			GENERAL_IO_EXCEPTION,
			GENERAL_PARSE_EXCEPTION,
			
			/** The supplied Bandcamp API key was rejected */
			INVALID_API_KEY,
			
			/** Bad API version */
			BAD_API_VERSION,
			
			/** error field included in response where error is set to false */
			INVALID_ERROR_STATUS,
			
		}
				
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
	
	/** Create a new BandcampClient with the supplied apiKey. A HTTP client must be supplied
	 * before this class can be used to retrieve information from Bandcamp. The default
	 * page size for list responses is 50, but this can be modified via the 
	 * {{@link #setResultPageSize(long)} method. 
	 * 
	 * @param apiKey The songkick-supplied API key for this application.
	 */
	public BandcampClient(String apiKey) {
		this.apiKey = apiKey; // @TODO queryStringEscape
	}
	
	public void setHttpClient(HttpClient httpClient) {
		this.httpClient = httpClient;
	}
	
	/*
	public void setResultPageSize(long resultPageSize) {
		this.resultPageSize = resultPageSize;
	}
	*/
	
	public static class Band {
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
	
	public enum DownloadType {
		FREE, PAID
	}
	
	public static class Album {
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
	
	public static class Track {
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

	
	public static class Url {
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
	
	
	public Band getBandInfo(long bandId) throws BandcampException {
		try {
			
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/info" + 
				"?band_id=" + bandId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject bandJs = new JSONObject(tokener);
			checkApiResultsJsForError(bandJs);
			Band band = toBand(bandJs);
			if (band.getId()!=bandId) {
				throw new BandcampException("Returned bandId (" + band.getId() + ") " +
					"does not match requested bandId (" + bandId + ")");
			}
			return band;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (bandId=" + bandId + ")", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving band " + bandId, ioe);
		}
	}

	public Album getAlbumInfo(long albumId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/album/2/info" + 
				"?album_id=" + albumId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject albumJs = new JSONObject(tokener);
			checkApiResultsJsForError(albumJs);
			Album album = toAlbum(albumJs, true, albumId);
			return album;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (albumId=" + albumId + ")", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving album " + albumId, ioe);
		}
	}

	public Track getTrackInfo(long trackId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/track/1/info" + 
				"?track_id=" + trackId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject trackJs = new JSONObject(tokener);
			checkApiResultsJsForError(trackJs);
			Track track = toTrack(trackJs);
			if (track.getId()!=trackId) {
				throw new BandcampException("Returned trackId (" + track.getId() + ") " +
					"does not match requested trackId (" + trackId + ")");
			}
			return track;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (albumId=" + trackId + ")", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving album " + trackId, ioe);
		}
	}

	
	public Url getUrlInfo(String url) throws BandcampException {
		try {
			Url urlObj = new Url();
			
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/url/1/info" + 
				"?url=" + URLEncoder.encode(url, "UTF-8") + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject apiResultJs = new JSONObject(tokener);
			checkApiResultsJsForError(apiResultJs);
			
			if (apiResultJs.has("track_id")) { urlObj.setTrackId(apiResultJs.getLong("track_id")); }
			if (apiResultJs.has("album_id")) { urlObj.setTrackId(apiResultJs.getLong("album_id")); }
			if (apiResultJs.has("band_id")) { urlObj.setTrackId(apiResultJs.getLong("band_id")); }
			return urlObj;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (url='" + url + "')", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving url '" + url + "'", ioe);
		}
	}
	
	public List<Band> getBandsByName(String name) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/search" + 
				"?name=" + URLEncoder.encode(name, "UTF-8") + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject apiResultJs = new JSONObject(tokener);
			checkApiResultsJsForError(apiResultJs);
			JSONArray resultsJs = apiResultJs.getJSONArray("results");
			List<Band> bands = new ArrayList<Band>(resultsJs.length());
			for (int i=0; i<resultsJs.length(); i++) {
				JSONObject bandJs = resultsJs.getJSONObject(i);
				Band band = toBand(bandJs);
				bands.add(band);
			}
			return bands;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (name='" + name + "')", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving bandsByName '" + name + "'", ioe);
		}
	}
	
	/** Return list of Track and Album objects */
	public List<Object> getBandDiscography(long bandId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/discography" + 
				"?band_id=" + bandId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream()));
			JSONObject apiResultJs = new JSONObject(tokener);
			checkApiResultsJsForError(apiResultJs);
			JSONArray resultsJs = apiResultJs.getJSONArray("discography");
			List<Object> result = new ArrayList<Object>(resultsJs.length());
			for (int i=0; i<resultsJs.length(); i++) {
				JSONObject itemJs = resultsJs.getJSONObject(i);
				if (itemJs.has("track_id")) {
					Track track = toTrack(itemJs);
					result.add(track);
				} else if (itemJs.has("album_id")) {
					Album album = toAlbum(itemJs, false, itemJs.getLong("album_id"));
					result.add(album);
				} else {
					throw new BandcampException("No track_id or album_id returned (bandId=" + bandId + 
						", result index=" + i + ")");
				}
			}
			return result;
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response (bandId=" + bandId + ")", jsone);
		} catch (IOException ioe) {
			throw new BandcampException("Error retrieving bandDiscography; bandId=" + bandId, ioe);
		}
	}
	
	private static Band toBand(JSONObject bandJs) throws JSONException {
		Band band = new Band();
		band.setId(bandJs.getLong("band_id"));
		band.setName(bandJs.getString("name"));
		band.setSubdomain(bandJs.getString("subdomain"));
		band.setUrl(bandJs.getString("url"));
		band.setOffsiteUrl(bandJs.getString("offsite_url"));
		return band;
	}
	
	/** Return information for an album.
	 * 
	 * <p>The following fields may not be set in the returned object:
	 * bandId, title, smallArtUrl, largeArtUrl, artist, about, credits
	 * 
	 * 
	 * @param albumJs
	 * @param hasTracks false if this is an album returned by the
	 *   getDiscography() call.
	 * @param setAlbumId
	 * @return
	 * @throws JSONException
	 * @throws BandcampException
	 */
	private static Album toAlbum(JSONObject albumJs, boolean hasTracks, long setAlbumId) throws JSONException, BandcampException {
		Album album = new Album();
		if (setAlbumId==-1) {
			album.setId(albumJs.getLong("album_id"));
		} else {
			album.setId(setAlbumId);
		}
		if (albumJs.has("band_id")) {
			album.setBandId(albumJs.getLong("band_id"));
		}
		album.setTitle(albumJs.getString("title"));
		album.setReleaseDate(new Date(albumJs.getLong("release_date")*1000));
		if (albumJs.has("downloadable")) {
			long downloadable = albumJs.getLong("downloadable");
			if (downloadable!=1 && downloadable!=2) {
				throw new BandcampException("Unknown downloadable value " + downloadable +
					" (expected 1 or 2)");
			}
			DownloadType downloadType = downloadable==1 ? DownloadType.FREE : DownloadType.PAID;
			album.setDownloadType(downloadType);
		}
		
		if (hasTracks) {
			JSONArray tracksJs = albumJs.getJSONArray("tracks");
			List<Track> tracks = new ArrayList<Track>(tracksJs.length());
			for (int i = 0; i < tracksJs.length(); i++) {
				JSONObject trackJs = tracksJs.getJSONObject(i);
				Track track = toTrack(trackJs);
				tracks.add(track);
			}
		}
		if (albumJs.has("about")) {
			album.setAboutText(albumJs.getString("about"));
		}
		if (albumJs.has("credits")) {
			album.setCreditsText(albumJs.getString("credits"));
		}
		if (albumJs.has("small_art_url")) {
			album.setSmallArtUrl(albumJs.getString("small_art_url"));
		}
		if (albumJs.has("large_art_url")) {
			album.setLargeArtUrl(albumJs.getString("large_art_url"));
		}
		if (albumJs.has("artist")) {
			album.setArtist(albumJs.getString("artist"));
		}
		return album;
	}
	
	/** Return track information.
	 * 
	 * <p>The following fields may not be set in the returned object:
	 * smallArtUrl, largeArtUrl, artist, about, credits, downloadType
	 * 
	 * @param trackJs
	 * @return
	 * @throws JSONException
	 * @throws BandcampException
	 */
	private static Track toTrack(JSONObject trackJs) throws JSONException, BandcampException {
		Track track = new Track();
		track.setId(trackJs.getLong("track_id"));
		track.setAlbumId(trackJs.getLong("album_id"));
		track.setBandId(trackJs.getLong("band_id"));
		track.setTitle(trackJs.getString("title"));
		track.setNumber(trackJs.getLong("number"));
		track.setDuration(trackJs.getDouble("duration"));
		if (trackJs.has("release_date")) {
			track.setReleaseDate(new Date(trackJs.getLong("release_date")*1000));
		}
		if (trackJs.has("downloadable")) {
			long downloadable = trackJs.getLong("downloadable");
			if (downloadable!=1 && downloadable!=2) {
				throw new BandcampException("Unknown downloadable value " + downloadable +
					" (expected 1 or 2)");
			}
			DownloadType downloadType = downloadable==1 ? DownloadType.FREE : DownloadType.PAID;
			track.setDownloadType(downloadType);
		}
		track.setUrl(trackJs.getString("url"));
		track.setLyrics(trackJs.getString("lyrics"));
		if (trackJs.has("about")) {
			track.setAboutText(trackJs.getString("about"));
		}
		if (trackJs.has("credits")) {
			track.setCreditsText(trackJs.getString("credits"));
		}
		if (trackJs.has("small_art_url")) {
			track.setSmallArtUrl(trackJs.getString("small_art_url"));
		}
		if (trackJs.has("large_art_url")) {
			track.setLargeArtUrl(trackJs.getString("large_art_url"));
		}
		if (trackJs.has("artist")) {
			track.setArtist(trackJs.getString("artist"));
		}
		return track;
	}
	
	private static void checkApiResultsJsForError(JSONObject apiResultsJs) throws BandcampException {
		try {
			if (apiResultsJs.has("error")) {
				if (apiResultsJs.getBoolean("error")==true) {
					String message = apiResultsJs.getString("error_message");
					throw new BandcampException(message);
				} else {
					throw new BandcampException("Error response where error is false (expected true)", 
						BandcampException.ErrorCode.INVALID_ERROR_STATUS);
				}
				
			}
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response", jsone);
		}
	}
}
