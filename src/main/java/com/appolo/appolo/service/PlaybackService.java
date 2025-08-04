package com.appolo.appolo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appolo.appolo.entity.Song;
import com.appolo.appolo.entity.User;
import com.appolo.appolo.entity.UserPlayback;
import com.appolo.appolo.enums.PlaybackStatus;
import com.appolo.appolo.repository.SongRepo;
import com.appolo.appolo.repository.UserPlaybackRepository;
import com.appolo.appolo.repository.UserRepo;

@Service
public class PlaybackService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private SongRepo songRepo;

    @Autowired
    private UserPlaybackRepository playbackRepo;

    public UserPlayback play(String email, Long songId) {
        User user = userRepo.findByEmail(email).orElseThrow();
        Song song = songRepo.findById(songId).orElseThrow();

        UserPlayback playback = playbackRepo.findByUser_Email(email)
                .orElse(new UserPlayback());

        playback.setUser(user);
        playback.setCurrentSong(song);
        playback.setStatus("PLAYING");
        return playbackRepo.save(playback);
    }

    public UserPlayback pause(String email) {
        UserPlayback playback = playbackRepo.findByUser_Email(email).orElseThrow();
        playback.setStatus("PAUSED");
        return playbackRepo.save(playback);
    }

    public UserPlayback resume(String email) {
        UserPlayback playback = playbackRepo.findByUser_Email(email).orElseThrow();
        playback.setStatus("PLAYING");
        return playbackRepo.save(playback);
    }

    public UserPlayback stop(String email) {
        UserPlayback playback = playbackRepo.findByUser_Email(email).orElseThrow();
        playback.setStatus("STOPPED");
       
        return playbackRepo.save(playback);
    }

    public UserPlayback current(String email) {
        return playbackRepo.findByUser_Email(email).orElseThrow();
    }
}
