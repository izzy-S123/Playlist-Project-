/**
 * Secondary operations for a music playlist.
 */
public interface PlaylistPartOne extends KernelPart {

    /**
     * Returns the position of the first occurrence of a song.
     *
     * @param song
     *            the song to search for
     * @return the index of the song, or -1 if not found
     * @requires {@code song is not null}
     * @ensures {@code if song is in this then indexOfSong is the smallest
     *          index where this[index] = song, else indexOfSong = -1}
     */
    int indexOfSong(String song);

    /**
     * Reports whether this playlist contains a song.
     *
     * @param song
     *            the song to search for
     * @return true if present, false otherwise
     * @requires {@code song is not null}
     * @ensures {@code containsSong = (song is in this)}
     */
    boolean containsSong(String song);

    /**
     * Randomly rearranges the songs in this playlist.
     *
     * @updates this
     * @ensures {@code this is a permutation of #this}
     */
    void shufflePlaylist();

    /**
     * Appends another playlist to this playlist.
     *
     * @param other
     *            the playlist to append
     * @updates this
     * @requires {@code other is not null and other != this}
     * @ensures {@code this = #this * other and other = #other}
     */
    void mergePlaylist(PlaylistPartOne other);

    /**
     * Removes duplicate songs while preserving first occurrences.
     *
     * @updates this
     * @ensures {@code this contains no duplicate song titles, and this is
     *          #this with every repeat occurrence of a song removed, keeping
     *          the order of first occurrences}
     */
    void removeDuplicates();

    /**
     * Returns a randomly selected song.
     *
     * @return a randomly selected song
     * @requires {@code this.sizePlaylist() > 0}
     * @ensures {@code randomSong is in this}
     */
    String randomSong();
}

/*
 * Citations: // Note: Credit for organizational ideas and structure referenced
 * from: // https://ds.cs.rutgers.edu/assignment-music-playlist/ //
 * https://stackoverflow.com/questions/68041316/spotify-playlist-mini-project //
 * https://medium.com/@dhaulakhandid2003/music-juke-box-building-a-simple-java-
 * music-player-with-swing-737dd07eefe5 //
 * https://www.w3resource.com/java-exercises/oop/java-oop-exercise-15.php
 */
