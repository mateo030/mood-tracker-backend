package com.moodtracker.moodtrackerapp.Controller;

import com.moodtracker.moodtrackerapp.Dto.UserRequest;
import com.moodtracker.moodtrackerapp.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> addMood(@RequestBody UserRequest userRequest) {
        userService.insert(userRequest);
        URI location = URI.create("/moods/" + userRequest.getId());
        return ResponseEntity.created(location).build();
    }
}
