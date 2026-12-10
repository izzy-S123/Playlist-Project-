
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for PlaylistProject.
 */
public final class PlaylistProjectTests {

    /**
     * Number of songs used in multi-song test playlists.
     */
    private static final int THREE = 3;

    /**
     * Tests adding songs and checking playlist size and song positions.
     */
    @Test
    public void testNewSongAndSize() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");
        playlist.newSong("Song B");
        playlist.newSong("Song C");

        assertEquals(THREE, playlist.sizePlaylist());
        assertEquals("Song A", playlist.getSongPosition(0));
        assertEquals("Song B", playlist.getSongPosition(1));
        assertEquals("Song C", playlist.getSongPosition(2));
    }

    /**
     * Tests deleting a song by index and updating the remaining list.
     */
    @Test
    public void testDeleteSong() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");
        playlist.newSong("Song B");
        playlist.newSong("Song C");

        assertEquals("Song B", playlist.deleteSong(1));
        assertEquals(2, playlist.sizePlaylist());
        assertEquals("Song A", playlist.getSongPosition(0));
        assertEquals("Song C", playlist.getSongPosition(1));
    }

    /**
     * Tests swapping two songs in the playlist.
     */
    @Test
    public void testSwapSongs() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");
        playlist.newSong("Song B");

        playlist.swapSongs(0, 1);

        assertEquals("Song B", playlist.getSongPosition(0));
        assertEquals("Song A", playlist.getSongPosition(1));
    }

    /**
     * Tests finding the index of existing and missing songs.
     */
    @Test
    public void testIndexOfSong() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");
        playlist.newSong("Song B");

        assertEquals(0, playlist.indexOfSong("Song A"));
        assertEquals(1, playlist.indexOfSong("Song B"));
        assertEquals(-1, playlist.indexOfSong("Song C"));
    }

    /**
     * Tests checking whether a song is present in the playlist.
     */
    @Test
    public void testContainsSong() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");

        assertTrue(playlist.containsSong("Song A"));
        assertFalse(playlist.containsSong("Song B"));
    }

    /**
     * Tests shuffling the playlist while preserving size and songs.
     */
    @Test
    public void testShufflePlaylist() {
        PlaylistProject playlist = new PlaylistProject();

        playlist.newSong("Song A");
        playlist.newSong("Song B");
        playlist.newSong("Song C");

        playlist.shufflePlaylist();

        assertEquals(THREE, playlist.sizePlaylist());
        assertTrue(playlist.containsSong("Song A"));
        assertTrue(playlist.containsSong("Song B"));
        assertTrue(playlist.containsSong("Song C"));
    }
}
