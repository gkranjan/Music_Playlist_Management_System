
package com.music;

public class Playlist {

    private int songId;
    private String songName;
    private String artistName;

    public Playlist(int songId, String songName, String artistName) {
        this.songId = songId;
        this.songName = songName;
        this.artistName = artistName;
    }

    public int getSongId() {
        return songId;
    }

    public String getSongName() {
        return songName;
    }

    public String getArtistName() {
        return artistName;
    }

    @Override
    public String toString() {
        return "Song ID: " + songId +
                ", Song: " + songName +
                ", Artist: " + artistName;
    }
}
