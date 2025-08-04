package com.appolo.appolo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private String genre;
    private String url;

    // Constructors
    public Song() {}

    public Song(String title, String artist, String genre, String url) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.url = url;
    }

    public Song(Long id, String title, String artist, String genre, String url) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.url = url;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
