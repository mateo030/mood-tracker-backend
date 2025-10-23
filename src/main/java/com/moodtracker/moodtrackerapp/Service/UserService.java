package com.moodtracker.moodtrackerapp.Service;

import com.moodtracker.moodtrackerapp.Dto.UserRequest;
import com.moodtracker.moodtrackerapp.Mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public void insert(UserRequest userRequest) {
        userMapper.insert(userRequest);
    }
}
