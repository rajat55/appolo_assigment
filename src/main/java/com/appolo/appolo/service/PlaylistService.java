package com.appolo.appolo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appolo.appolo.entity.Playlist;
import com.appolo.appolo.entity.Song;
import com.appolo.appolo.entity.User;
import com.appolo.appolo.repository.PlaylistRepository;
import com.appolo.appolo.repository.SongRepo;
import com.appolo.appolo.repository.UserRepo;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepo;

    @Autowired
    private SongRepo songRepo;

    @Autowired
    private UserRepo userRepo;

    public Playlist createPlaylist(Long userId, String name) {
        User user = userRepo.findById(userId).orElseThrow();
        Playlist playlist = new Playlist();
        playlist.setName(name);
        playlist.setUser(user);
        return playlistRepo.save(playlist);
    }

    public Playlist addSongToPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepo.findById(playlistId).orElseThrow();
        Song song = songRepo.findById(songId).orElseThrow();
        playlist.getSongs().add(song);
        return playlistRepo.save(playlist);
    }

    public Playlist removeSongFromPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepo.findById(playlistId).orElseThrow();
        playlist.getSongs().removeIf(song -> song.getId().equals(songId));
        return playlistRepo.save(playlist);
    }

    public List<Playlist> getPlaylistsByUser(Long userId) {
        return playlistRepo.findByUserId(userId);
    }
}
