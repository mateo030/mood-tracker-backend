package com.moodtracker.moodtrackerapp.Mapper;

import com.moodtracker.moodtrackerapp.Dto.UserRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO users_tbl (user_name, user_password) VALUES (#{userName}, #{userPassword})")
    @Options(useGeneratedKeys=true, keyProperty="id")
    int insert(UserRequest mood);
}