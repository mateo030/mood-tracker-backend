package com.moodtracker.moodtrackerapp.Dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MoodRequest {

    @NotNull
    private Integer userId;

    @NotNull
    private String mood;

    @Size(min=1, max=100)
    private String note;

    public @NotNull String getMood() {
        return mood;
    }

    public void setMood(@NotNull String mood) {
        this.mood = mood;
    }

    public @Size(min = 1, max = 100) String getNote() {
        return note;
    }

    public void setNote(@Size(min = 1, max = 100) String note) {
        this.note = note;
    }

    @NotNull
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(@NotNull Integer userId) {
        this.userId = userId;
    }

}
