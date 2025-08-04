package com.appolo.appolo.controler;

import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appolo.appolo.entity.Playlist;
import com.appolo.appolo.service.PlaylistService;

@RestController
@RequestMapping("/playlist")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping("/create")
    public Playlist create(@RequestParam Long userId, @RequestParam String name) {
        return playlistService.createPlaylist(userId, name);
    }

    @PostMapping("/{playlistId}/add")
    public Playlist addSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return playlistService.addSongToPlaylist(playlistId, songId);
    }

    @DeleteMapping("/{playlistId}/remove")
    public Playlist removeSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return playlistService.removeSongFromPlaylist(playlistId, songId);
    }

    @GetMapping("/user/{userId}")
    public List<Playlist> getUserPlaylists(@PathVariable Long userId) {
        return playlistService.getPlaylistsByUser(userId);
    }
}
