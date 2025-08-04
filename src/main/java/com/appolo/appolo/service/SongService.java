package com.appolo.appolo.service;



import com.appolo.appolo.entity.Song;

import java.util.List;

public interface SongService {
    Song addSong(Song song);
    List<Song> getAllSongs();
    List<Song> searchByTitle(String title);
    List<Song> searchByArtist(String artist);
    List<Song> searchByGenre(String genre);
}

