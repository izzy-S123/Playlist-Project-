import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Playlist kernel implementation using an OSU Sequence.
 */
public class PlaylistProject extends PlaylistPartTwo {

    /**
     * Representation of this playlist.
     */
    private Sequence<String> songList;

    /**
     * No-argument constructor.
     */
    public PlaylistProject() {
        this.songList = new Sequence1L<String>();
    }

    @Override
    public final void newSong(String song) {
        assert song != null : "Violation of: song is not null";

        this.songList.add(this.songList.length(), song);
    }

    @Override
    public final String deleteSong(int index) {
        assert index >= 0 && index < this.songList
                .length() : "Violation of: index is valid";

        return this.songList.remove(index);
    }

    @Override
    public final String getSongPosition(int index) {
        assert index >= 0 && index < this.songList
                .length() : "Violation of: index is valid";

        return this.songList.entry(index);
    }

    @Override
    public final int sizePlaylist() {
        return this.songList.length();
    }

    @Override
    public final void swapSongs(int index1, int index2) {
        assert index1 >= 0 && index1 < this.songList
                .length() : "Violation of: index1 is valid";
        assert index2 >= 0 && index2 < this.songList
                .length() : "Violation of: index2 is valid";

        String firstSong = this.songList.entry(index1);
        String secondSong = this.songList.entry(index2);

        this.songList.replaceEntry(index1, secondSong);
        this.songList.replaceEntry(index2, firstSong);
    }

    @Override
    public final void clear() {
        this.songList.clear();
    }

    @Override
    public final KernelPart newInstance() {
        return new PlaylistProject();
    }

    @Override
    public final void transferFrom(KernelPart source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";

        PlaylistProject localSource = (PlaylistProject) source;

        this.songList.transferFrom(localSource.songList);
    }
}

/*
 * Citations: Note: Credit for organizational ideas and structure referenced
 * from: https://ds.cs.rutgers.edu/assignment-music-playlist/
 * https://stackoverflow.com/questions/68041316/spotify-playlist-mini-project
 * https://medium.com/@dhaulakhandid2003/music-juke-box-building-a-simple-java-
 * music-player-with-swing-737dd07eefe5
 * https://www.w3resource.com/java-exercises/oop/java-oop-exercise-15.php
 */
