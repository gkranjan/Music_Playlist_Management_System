
package com.music;

import java.util.LinkedList;
import java.util.Iterator;

public class PlaylistService {

    private LinkedList<Playlist> songs = new LinkedList<Playlist>();

    // Add song at beginning
    public void addFirst(Playlist song) {

        songs.addFirst(song);

        System.out.println("Song added at beginning!");
    }

    // Add song at end
    public void addLast(Playlist song) {

        songs.addLast(song);

        System.out.println("Song added at end!");
    }

    // Display all songs
    public void displaySongs() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty!");
            return;
        }

        for (Playlist song : songs) {
            System.out.println(song);
        }
    }

    // Play first song
    public void playFirstSong() {

        if (songs.isEmpty()) {
            System.out.println("No songs available!");
            return;
        }

        System.out.println("Now Playing: " + songs.getFirst());
    }

    // Play last song
    public void playLastSong() {

        if (songs.isEmpty()) {
            System.out.println("No songs available!");
            return;
        }

        System.out.println("Now Playing: " + songs.getLast());
    }

    // Remove first song
    public void removeFirstSong() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty!");
            return;
        }

        System.out.println("Removed: " + songs.removeFirst());
    }

    // Remove last song
    public void removeLastSong() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty!");
            return;
        }

        System.out.println("Removed: " + songs.removeLast());
    }

    // Search song by ID
    public void searchSong(int id) {

        for (Playlist song : songs) {

            if (song.getSongId() == id) {

                System.out.println("Song found: " + song);
                return;
            }
        }

        System.out.println("Song not found!");
    }

    // Remove song by ID
    public void removeSongById(int id) {

        Iterator<Playlist> iterator = songs.iterator();

        while (iterator.hasNext()) {

            Playlist song = iterator.next();

            if (song.getSongId() == id) {

                iterator.remove();

                System.out.println("Song removed successfully!");
                return;
            }
        }

        System.out.println("Song not found!");
    }
}
