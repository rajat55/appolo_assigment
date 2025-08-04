package com.appolo.appolo.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.appolo.appolo.entity.UserPlayback;
import com.appolo.appolo.service.PlaybackService;

@RestController
@RequestMapping("/playback")
public class PlaybackController {

    @Autowired
    private PlaybackService playbackService;

    @PostMapping("/play")
    public UserPlayback play(@RequestParam String email, @RequestParam Long songId) {
        return playbackService.play(email, songId);
    }

    @PostMapping("/pause")
    public UserPlayback pause(@RequestParam String email) {
        return playbackService.pause(email);
    }

    @PostMapping("/resume")
    public UserPlayback resume(@RequestParam String email) {
        return playbackService.resume(email);
    }

    @PostMapping("/stop")
    public UserPlayback stop(@RequestParam String email) {
        return playbackService.stop(email);
    }

    @GetMapping("/current")
    public UserPlayback getCurrent(@RequestParam String email) {
        return playbackService.current(email);
    }
}
