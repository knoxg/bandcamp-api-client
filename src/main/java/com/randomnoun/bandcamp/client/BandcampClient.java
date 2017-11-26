package com.randomnoun.bandcamp.client;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import com.randomnoun.bandcamp.to.Album;
import com.randomnoun.bandcamp.to.Band;
import com.randomnoun.bandcamp.to.DownloadType;
import com.randomnoun.bandcamp.to.Track;
import com.randomnoun.bandcamp.to.Url;

/** A client for the bandcamp API.
 * 
 * <p>Modules supported by this client:
 * 
 * <table>
 * <tr><th>Module</th><th>Version<th><th>Requests</th></tr>
 * <tr><td>Band</td><td>3</td><td>search (single name): {@link BandcampClient#getBandsByName(String)}, 
 *   discography (single bandId): {@link BandcampClient#getBandDiscography(long)}, 
 *   info (single bandId): {@link BandcampClient#getBandInfo(long)}</tr>
 * <tr><td>Album</td><td>2</td><td>info: {@link BandcampClient#getAlbumInfo(long)}</td></tr>
 * <tr><td>Track</td><td>3</td><td>info: {@link BandcampClient#getTrackInfo(long)}</td></tr>
 * <tr><td>URL</td><td>1</td><td>info: {@link BandcampClient#getUrlInfo(String)}</td></tr>
 * </table>
 * 
 * @author knoxg
 * @version $Id$
 * @see "http://bandcamp.com/developer"
 */
public class BandcampClient {

    /** A revision marker to be used in exception stack traces. */
    public static final String _revision = "$Id$";

	private String apiKey;
	
	HttpClient httpClient; 

	/** Create a new BandcampClient with the supplied apiKey. A HTTP client must be supplied
	 * before this class can be used to retrieve information from Bandcamp. The default
	 * page size for list responses is 50, but this can be modified via the 
	 * 
	 * @param apiKey The bandcamp-supplied API key for this application.
	 */
	public BandcampClient(String apiKey) {
		this.apiKey = apiKey; // @TODO queryStringEscape
	}
	
	public void setHttpClient(HttpClient httpClient) {
		this.httpClient = httpClient;
	}
	
	/** Returns information about a band.
	 * 
	 * @param bandId the numeric id of the band
	 * @return a Band object containing information about a band
	 * @throws BandcampException
	 */
	public Band getBandInfo(long bandId) throws BandcampException {
		try {
			
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/info" + 
				"?band_id=" + bandId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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

	/** Returns information about an album
	 * 
	 * @param albumId the numeric id of the album you want info about
	 * @return an Album object containing information about an album
	 * @throws BandcampException
	 */
	public Album getAlbumInfo(long albumId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/album/2/info" + 
				"?album_id=" + albumId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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

	/** Returns information about a track.
	 * 
	 * @param trackId the numeric id of the track
	 * @return a Track object containing information about a track
	 * @throws BandcampException
	 */
	public Track getTrackInfo(long trackId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/track/1/info" + 
				"?track_id=" + trackId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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

	/** Resolves a Bandcamp URL to its band, album or track
	 * 
	 * @param url the Bandcamp URL of a band, album or track that you want to resolve. The scheme ("http://") is optional. 
	 * @return a Url object containing band, track and album information about the url
	 * @throws BandcampException
	 */
	public Url getUrlInfo(String url) throws BandcampException {
		try {
			Url urlObj = new Url();
			
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/url/1/info" + 
				"?url=" + URLEncoder.encode(url, "UTF-8") + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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

	/** Searches for bands by name. The names must match exactly, except that case is ignored.
     * You can search for more than one name at a time by separating the URL-encoded names with commas. 
     * There's a limit of 12 names in a single request.
	 * 
	 * @param name one or more band names to search for, comma separated. There is currently a maximum of 12 names at a time
	 * @return List of matching bands. 
	 * @throws BandcampException
	 */
	public List<Band> getBandsByName(String name) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/search" + 
				"?name=" + URLEncoder.encode(name, "UTF-8") + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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
	
	/** Returns a band's discography. This is the "top level" discography, meaning all of the band's 
	 * albums and tracks that aren't on an album. To get an album's tracks you use the album/info function.
	 * 
	 * <p>This call can be used in batch mode, where you can specify multiple band ids separated by commas. 
	 * All the discographies for the bands are fetched in one call and returned to you in a hash, mapping 
	 * the band ids to individual discography blobs. 
	 * 
	 * <p>Returns list of {@link com.randomnoun.bandcamp.to.Track} and {@link com.randomnoun.bandcamp.to.Album} 
	 * objects 
	 *
	 * @param bandId the numeric id of the band
	 * 
	 * @return a list of {@link com.randomnoun.bandcamp.to.Track} and {@link com.randomnoun.bandcamp.to.Album} 
	 *   objects 
	 */
	public List<Object> getBandDiscography(long bandId) throws BandcampException {
		try {
			GetMethod getMethod = new GetMethod("http://api.bandcamp.com/api/band/3/discography" + 
				"?band_id=" + bandId + 
				"&key=" + apiKey);
			httpClient.executeMethod(getMethod);
			// NB: the charset in the response is returned as "ISO-8859-1" on this machine, 
			// but the byte stream supplied by bandcamp needs to be parsed as "UTF8".  
			JSONTokener tokener = new JSONTokener(new InputStreamReader(getMethod.getResponseBodyAsStream(), "UTF8" /*getMethod.getResponseCharSet()*/));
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
	 * 
	 * @return information for an album.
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
	 * @return track information.
	 * @throws JSONException
	 * @throws BandcampException
	 */
	private static Track toTrack(JSONObject trackJs) throws JSONException, BandcampException {
		Track track = new Track();
		track.setId(trackJs.getLong("track_id"));
		// track.setAlbumId(trackJs.getLong("album_id")); not found
		track.setBandId(trackJs.getLong("band_id"));
		track.setTitle(trackJs.getString("title"));
		// track.setNumber(trackJs.getLong("number")); not found
		// track.setDuration(trackJs.getDouble("duration")); not found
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
		// track.setLyrics(trackJs.getString("lyrics")); // not found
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
						ErrorCode.INVALID_ERROR_STATUS);
				}
				
			}
		} catch (JSONException jsone) {
			throw new BandcampException("Could not parse JSON response", jsone);
		}
	}
}
