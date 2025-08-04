package com.appolo.appolo.entity;

import com.appolo.appolo.PlaybackStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class UserPlayback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Song getCurrentSong() {
		return currentSong;
	}

	public void setCurrentSong(Song currentSong) {
		this.currentSong = currentSong;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@OneToOne
    private User user;

    public UserPlayback(Long id, User user, Song currentSong, String status) {
		super();
		this.id = id;
		this.user = user;
		this.currentSong = currentSong;
		this.status = status;
	}

	@ManyToOne
    private Song currentSong;

    public UserPlayback() {
		super();
		// TODO Auto-generated constructor stub
	}

	
    private String status;

    // + getters/setters
}
