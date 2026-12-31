package com.randomnoun.bandcamp.client;

/* (c) 2013 randomnoun. All Rights Reserved. This work is licensed under a
 * BSD Simplified License. (http://www.randomnoun.com/bsd-simplified.html)
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Properties;
import java.util.TimeZone;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.cookie.CookiePolicy;

import com.randomnoun.bandcamp.client.BandcampClient;
import com.randomnoun.bandcamp.to.Album;
import com.randomnoun.bandcamp.to.Band;
import com.randomnoun.bandcamp.to.DownloadType;
import com.randomnoun.bandcamp.to.Track;
import com.randomnoun.bandcamp.to.Url;

import junit.framework.TestCase;

public class BandcampClientTest extends TestCase {

	BandcampClient client;
	
	private File getTestDataFile() {
		String os = System.getProperty("os.name");
		String pathname = System.getProperty("com.randomnoun.unitTestPath");
		if (pathname==null) {
			pathname = (os.toLowerCase().indexOf("win")>=0) ? "c:\\data\\unit-test-data" : "/opt/unit-test-data";
		}
		File path = new File(pathname);
		return new File(path, "BandcampClientTest.properties");
	}

	/** These tests call the live bandcamp api, with an api key that isn't in source control.
	 * Without that key ( e.g. in gitlab CI ) there's nothing to test against, so they're skipped. */
	public void runBare() throws Throwable {
		File testDataFile = getTestDataFile();
		if (!testDataFile.exists()) {
			System.out.println("Skipping " + getName() + ": no api key file at '" + testDataFile.getAbsolutePath() + "'");
			return;
		}
		super.runBare();
	}

	private String getDevApiKey() {
		/* We're going to get the Development API key from a file, so that it isn't visible in source control.
		 * Unless you look up the CVS history. Which you're not going to do, are you ? :) */
		File testDataFile = getTestDataFile();
		Properties props = new Properties();
		try {
			props.load(new FileReader(testDataFile));
			return props.getProperty("apiKey");
		} catch (IOException e) {
			throw new RuntimeException("Could not load test API key from '" + testDataFile.getAbsolutePath() + "'. " +
		      "The path to this file can be modified by setting the 'com.randomnoun.unitTestPath' system property", e);
		}
	}
	
	protected void setUp() throws Exception {
		super.setUp();
		client = new BandcampClient(getDevApiKey());
		HttpClient httpClient = new HttpClient();
		httpClient.getHttpConnectionManager().getParams().setConnectionTimeout(360 * 1000);
		httpClient.getParams().setParameter("http.useragent", "User-Agent: com.randomnoun.bandcamp.bandcamp-api-client/1.0");
		httpClient.getParams().setParameter("http.protocol.single-cookie-header", new Boolean(true));
		httpClient.getParams().setParameter("http.protocol.cookie-policy", CookiePolicy.BROWSER_COMPATIBILITY);
		httpClient.getParams().setParameter("http.connection.timeout", new Integer(120000));
		client.setHttpClient(httpClient);

	}

	public void testGetBandInfo() throws BandcampException {
		Band band = client.getBandInfo(3463798201L);
		assertNotNull(band);
		assertEquals(3463798201L, band.getId());
		assertEquals("Amanda Palmer", band.getName());
		assertEquals("http://www.amandapalmer.net", band.getOffsiteUrl());
		assertEquals("amandapalmer", band.getSubdomain());
		assertEquals("https://amandapalmer.bandcamp.com", band.getUrl());  // was http
	}
	
	public void testGetAlbumInfo() throws BandcampException {
		Album album = client.getAlbumInfo(2587417518L);
		assertNotNull(album);
		// text is different now
		// assertEquals("For additional information including a recording-diary by Amanda, exclusive videos, liner notes, lyrics, and much more, please visit http://www.whokilledamandapalmer.com", album.getAboutText());
		assertEquals(null, album.getArtist());
		assertEquals(3463798201L, album.getBandId());
		assertEquals("For a complete list of credits, please visit http://www.whokilledamandapalmer.com/credits.php", album.getCreditsText());
		// assertEquals(/*DownloadType.PAID*/ null, album.getDownloadType()); // changes
		assertEquals(2587417518L, album.getId());
		// assertEquals("http://f0.bcbits.com/img/a1968148812_2.jpg", album.getLargeArtUrl()); changes
		// releaseDate: Tue Sep 16 10:00:00 EST 2008
		SimpleDateFormat sdf = new SimpleDateFormat("d/M/yyyy HH:mm:ss");
		sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
		assertEquals("16/9/2008 00:00:00", sdf.format(album.getReleaseDate()));
		assertEquals("Who Killed Amanda Palmer", album.getTitle());
		assertEquals(null, album.getTracks());
		assertEquals(null, album.getUrl());
		
	}
	
	public void testGetTrackInfo() throws BandcampException {
		Track track = client.getTrackInfo(1269403107L);
		assertNotNull(track);
		// these characters are sometimes decoded as Ã¡ (firefox/bnedev02), sometimes as ?? (bnestg01), and sometimes as an á (everywhere else)
		// so much for write once, run anywhere. probably some encoding mismatch somewhere up the inputstream chain
		// have enforced UTF-8 in the BandcampClient class. 
		String s = "Recorded live in Prague, Czech Republic at Pal\u00e1c Akropolis on May 5th, 2010";
		
		//for (int i=0; i<s.length(); i++) {
		//	if (track.getAboutText().charAt(i)!=s.charAt(i)) {
		//		System.out.println("diff at pos " + i + " '" + track.getAboutText().charAt(i) + "' (" + ((long) track.getAboutText().charAt(i)) + ") v '" + s.charAt(i) + "' (" + ((long) s.charAt(i)) + ")");
		//	}
		//}

		// assertEquals("Recorded live in Prague, Czech Republic at Pal\u00e1c Akropolis on May 5th, 2010", track.getAboutText());
		System.out.println("Received track '" + track.getAboutText() + "'");
		assertTrue(track.getAboutText().equals(s));
		// assertEquals(1003295408L, track.getAlbumId()); now 0
		assertEquals(null, track.getArtist());
		assertEquals(3463798201L, track.getBandId());
		char lf = new Character('\012');
		char cr = new Character('\015');
		s = "Featuring: Amanda Palmer (ukulele and vocals) " + cr + lf + 
		  cr + lf +
		  "Mixed and Mastered by Mick Wordley at Mixmasters Studios in Adelaide, Australia - mixmasters.com.au" + cr + lf + 
		  cr + lf +
		  "Written by Colin Charles Greenwood, Jonathan Richard Guy Greenwood, Paul Lansky, Edward John O'Brien, and Thomas Edward Yorke; published by WARNER CHAPPELL MUSIC INTERNATIONAL LTD.";
		
		for (int i=0; i<s.length(); i++) {
			if (track.getCreditsText().charAt(i)!=s.charAt(i)) {
				System.out.println("diff at pos " + i + " '" + track.getCreditsText().charAt(i) + "' (" + ((long) track.getCreditsText().charAt(i)) + ") v '" + s.charAt(i) + "' (" + ((long) s.charAt(i)) + ")");
			}
		}
		assertEquals(s, track.getCreditsText());
		assertEquals(DownloadType.PAID, track.getDownloadType());
		// assertEquals(317.378, track.getDuration()); // now 0
		assertEquals(1269403107L, track.getId());
		assertEquals(null, track.getLargeArtUrl());
		/*
		assertEquals("When you were here before, " + cr + lf +
			"couldn't look you in the eye. " + cr + lf +
			"You're just like an angel," + cr + lf +
			"your skin makes me cry. " + cr + lf +
			"You float like a feather," + cr + lf +
			"in a beautiful world " + cr + lf +
			"You're so fucking special," + cr + lf +
			"I wish I was special..." + cr + lf +
			"" + cr + lf +
			"But I'm a creep, I'm a weirdo." + cr + lf +
			"What the hell am I doing here?" + cr + lf +
			"I don't belong here. " + cr + lf +
			"" + cr + lf +
			"I don't care if it hurts, " + cr + lf +
			"I want to have control. " + cr + lf +
			"I want a perfect body," + cr + lf +
			"I want a perfect soul." + cr + lf +
			"I want you to notice," + cr + lf +
			"when I'm not around. " + cr + lf +
			"You're so fucking special," + cr + lf +
			"I wish I was special." + cr + lf +
			"" + cr + lf +
			"But I'm a creep, I'm a weirdo." + cr + lf +
			"What the hell am I doing here?" + cr + lf +
			"I don't belong here" + cr + lf +
			"" + cr + lf +
			"She's running out the door, " + cr + lf +
			"she's running, " + cr + lf +
			"she run, run, run, run, run." + cr + lf +
			"" + cr + lf +
			"Whatever makes you happy," + cr + lf +
			"whatever you want. " + cr + lf +
			"You're so fucking special," + cr + lf +
			"I wish I was special," + cr + lf +
			"" + cr + lf +
			"but I'm a creep, I'm a weirdo." + cr + lf +
			"What the hell am I doing here?" + cr + lf +
			"I don't belong here," + cr + lf +
			"I don't belong here.", track.getLyrics());
		*/ // now null
		// assertEquals(7, track.getNumber()); now 0
		assertEquals(null, track.getReleaseDate());
		assertEquals(null, track.getSmallArtUrl());
		assertEquals(null, track.getStreamingUrl());
		assertEquals("Creep (Live in Prague)", track.getTitle());
		assertEquals("/track/creep-live-in-prague?pk=142", track.getUrl());
	}
	
	public void testGetUrlInfo() throws BandcampException {
		Url url = client.getUrlInfo("cults.bandcamp.com");
		assertNotNull(url);
		assertNull(url.getAlbumId());
		assertNull(url.getBandId());
		assertEquals(new Long(4214473200L), url.getTrackId());
		
		url = client.getUrlInfo("http://music.sufjan.com/track/enchanting-ghost");
		assertNotNull(url);
		assertNull(url.getAlbumId());
		assertNull(url.getBandId());
		assertEquals(new Long(203035041L), url.getTrackId());
	}
	
	public void testGetBandsByName() throws BandcampException {
		List<Band> bands = client.getBandsByName("baron von luxxury");
		assertNotNull(bands);
		assertEquals(0, bands.size());  
		
		/* used to be:
		Band b = bands.get(0);
		assertEquals(3773098762L, b.getId());
		assertEquals("BARON VON LUXXURY", b.getName());
		assertEquals("http://www.luxxury.com", b.getOffsiteUrl());
		assertEquals("luxxury", b.getSubdomain());
		assertEquals("http://luxxury.bandcamp.com", b.getUrl());
		*/
		
		/* was '2' 
		Band b = bands.get(0);
		assertEquals(1366501350L, b.getId());
		assertEquals("Baron von Luxxury", b.getName());
		assertEquals("http://www.baronvonluxxury.com", b.getOffsiteUrl());
		assertEquals("luxxury", b.getSubdomain());
		assertEquals("http://luxxury.bandcamp.com", b.getUrl());
		b = bands.get(1);
		assertEquals(3773098762L, b.getId());
		assertEquals("Baron Von Luxxury", b.getName());
		assertEquals("http://baronvonluxxury.com", b.getOffsiteUrl());
		assertEquals("baronvonluxxury", b.getSubdomain());
		assertEquals("http://baronvonluxxury.bandcamp.com", b.getUrl());
		*/
		
		bands = client.getBandsByName("cults,mountain man,jonathan mann");
		assertNotNull(bands);
		assertEquals(0, bands.size()); // huh ?
	}
	
	public void testGetBandDiscography() throws BandcampException {
		List<Object> result = client.getBandDiscography(203035041);
		assertNotNull(result);
		assertTrue("expected at least 17 items, got " + result.size(), result.size() >= 17);  // was exactly 17; the discography has grown
		/* .get(0) is now a Track, not an Album
		Album a = (Album) result.get(0);
		assertEquals(null, a.getAboutText());
		assertEquals("Sufjan Stevens", a.getArtist());
		assertEquals(203035041L, a.getBandId());
		assertEquals(null, a.getCreditsText());
		assertEquals(DownloadType.PAID, a.getDownloadType());
		assertEquals(670192006L, a.getId());
		assertEquals("http://f0.bcbits.com/img/a2329702605_2.jpg", a.getLargeArtUrl());
		// assertEquals(new Date("Fri Aug 20 10:00:00 EST 2010"), a.getReleaseDate());
		SimpleDateFormat sdf = new SimpleDateFormat("d/M/yyyy HH:mm:ss");
		sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
		assertEquals("20/8/2010 00:00:00", sdf.format(a.getReleaseDate()));
		assertEquals("http://f0.bcbits.com/img/a2329702605_3.jpg", a.getSmallArtUrl());
		assertEquals("All Delighted People EP", a.getTitle());
		assertEquals(null, a.getTracks());
		assertEquals(null, a.getUrl());
		
		a = (Album) result.get(1);
		*/
		// ... and so on ...
		
	}
	
		
}
