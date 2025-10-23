package com.moodtracker.moodtrackerapp.Controller;

import com.moodtracker.moodtrackerapp.Dto.MoodRequest;

import com.moodtracker.moodtrackerapp.Service.MoodService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/moods")
public class MoodController {

    private final MoodService moodService;

    MoodController(MoodService moodService) {
        this.moodService = moodService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> addMood(@RequestBody MoodRequest moodRequest) {
        moodService.insert(moodRequest);
        URI location = URI.create("/moods/" + moodRequest.getUserId());
        return ResponseEntity.created(location).build();
    }
}
