package com.appolo.appolo.controler;


import com.appolo.appolo.entity.Song;
import com.appolo.appolo.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    @Autowired
    private SongService songService;

    @PostMapping("/add")
    public Song addSong(@RequestBody Song song) {
        return songService.addSong(song);
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    @GetMapping("/search/title")
    public List<Song> searchByTitle(@RequestParam String title) {
        return songService.searchByTitle(title);
    }

    @GetMapping("/search/artist")
    public List<Song> searchByArtist(@RequestParam String artist) {
        return songService.searchByArtist(artist);
    }

    @GetMapping("/search/genre")
    public List<Song> searchByGenre(@RequestParam String genre) {
        return songService.searchByGenre(genre);
    }
}
