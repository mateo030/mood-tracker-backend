package com.moodtracker.moodtrackerapp.Service;

import com.moodtracker.moodtrackerapp.Dto.MoodRequest;
import com.moodtracker.moodtrackerapp.Mapper.MoodMapper;
import org.springframework.stereotype.Service;

@Service
public class MoodService {

    private final MoodMapper moodMapper;

    public MoodService(MoodMapper moodMapper) {
        this.moodMapper = moodMapper;
    }

    public void insert(MoodRequest moodRequest) {
        moodMapper.insert(moodRequest);
    }
}
