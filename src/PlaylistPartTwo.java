/**
 * Abstract base implementation of secondary playlist operations.
 */
public abstract class PlaylistPartTwo implements PlaylistPartOne {

    /**
     * Multiplier used when computing playlist hash codes.
     */
    private static final int HASH_MULTIPLIER = 31;

    @Override
    public final int indexOfSong(String song) {
        assert song != null : "Violation of: song is not null";

        int result = -1;

        for (int i = 0; i < this.sizePlaylist() && result == -1; i++) {
            if (this.getSongPosition(i).equals(song)) {
                result = i;
            }
        }

        return result;
    }

    @Override
    public final boolean containsSong(String song) {
        assert song != null : "Violation of: song is not null";

        return this.indexOfSong(song) != -1;
    }

    @Override
    public final void shufflePlaylist() {
        for (int i = this.sizePlaylist() - 1; i > 0; i--) {
            int randomIndex = (int) (Math.random() * (i + 1));
            this.swapSongs(i, randomIndex);
        }
    }

    @Override
    public final void mergePlaylist(PlaylistPartOne other) {
        assert other != null : "Violation of: other is not null";
        assert other != this : "Violation of: other is not this";

        int originalSize = other.sizePlaylist();

        for (int i = 0; i < originalSize; i++) {
            this.newSong(other.getSongPosition(i));
        }
    }

    @Override
    public final void removeDuplicates() {
        int i = 0;

        while (i < this.sizePlaylist()) {
            String currentSong = this.getSongPosition(i);
            int j = i + 1;

            while (j < this.sizePlaylist()) {
                if (this.getSongPosition(j).equals(currentSong)) {
                    this.deleteSong(j);
                } else {
                    j++;
                }
            }

            i++;
        }
    }

    @Override
    public final String randomSong() {
        assert this.sizePlaylist() > 0 : "Violation of: playlist is not empty";

        int randomIndex = (int) (Math.random() * this.sizePlaylist());

        return this.getSongPosition(randomIndex);
    }

    @Override
    public final boolean equals(Object obj) {
        boolean result = false;

        if (obj == this) {
            result = true;
        } else if (obj instanceof PlaylistPartOne) {
            PlaylistPartOne other = (PlaylistPartOne) obj;

            if (this.sizePlaylist() == other.sizePlaylist()) {
                result = true;

                for (int i = 0; i < this.sizePlaylist() && result; i++) {
                    if (!this.getSongPosition(i)
                            .equals(other.getSongPosition(i))) {
                        result = false;
                    }
                }
            }
        }

        return result;
    }

    @Override
    public final int hashCode() {
        int result = 1;

        for (int i = 0; i < this.sizePlaylist(); i++) {
            result = HASH_MULTIPLIER * result
                    + this.getSongPosition(i).hashCode();
        }

        return result;
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder();

        result.append("[");

        for (int i = 0; i < this.sizePlaylist(); i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(this.getSongPosition(i));
        }

        result.append("]");

        return result.toString();
    }
}
