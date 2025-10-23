package com.moodtracker.moodtrackerapp.Mapper;

import com.moodtracker.moodtrackerapp.Dto.MoodRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface MoodMapper {

    @Insert("INSERT INTO moods_tbl (user_id, mood, note) VALUES (#{userId}, #{mood}, #{note})")
    @Options(useGeneratedKeys=true, keyProperty="id")
    int insert(MoodRequest mood);
}
