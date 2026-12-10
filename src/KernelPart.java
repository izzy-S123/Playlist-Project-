
import components.standard.Standard;

/**
 * Playlist kernel interface.
 *
 * A Playlist is an ordered sequence of song titles.
 */
public interface KernelPart extends Standard<KernelPart> {

    /**
     * Adds a song to the end of this playlist.
     *
     * @param song
     *            the song to add
     * @updates this
     * @requires {@code song is not null}
     * @ensures {@code this = #this * <song>}
     */
    void newSong(String song);

    /**
     * Removes and returns the song at the specified position.
     *
     * @param index
     *            the position of the song
     * @return the removed song
     * @updates this
     * @requires {@code 0 <= index < this.sizePlaylist()}
     * @ensures {@code deleteSong = #this[index]}
     */
    String deleteSong(int index);

    /**
     * Returns the song at the specified position.
     *
     * @param index
     *            the position of the song
     * @return the song at the specified position
     * @requires {@code 0 <= index < this.sizePlaylist()}
     * @ensures {@code getSongPosition = #this[index]}
     */
    String getSongPosition(int index);

    /**
     * Returns the number of songs in this playlist.
     *
     * @return the number of songs
     * @ensures {@code sizePlaylist = |this|}
     */
    int sizePlaylist();

    /**
     * Exchanges the positions of two songs.
     *
     * @param index1
     *            the first position
     * @param index2
     *            the second position
     * @updates this
     * @requires {@code 0 <= index1 < this.sizePlaylist() and
     *           0 <= index2 < this.sizePlaylist()}
     * @ensures {@code the entries at index1 and index2 are exchanged}
     */
    void swapSongs(int index1, int index2);
}
