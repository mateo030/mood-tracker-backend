package com.moodtracker.moodtrackerapp.Dto;

import jakarta.validation.constraints.NotNull;

public class UserRequest {

    @NotNull
    private Integer id;

    @NotNull
    private String userName;

    @NotNull
    private String userPassword;

    public @NotNull Integer getId() {
        return id;
    }

    public void setId(@NotNull Integer id) {
        this.id = id;
    }

    public @NotNull String getUserName() {
        return userName;
    }

    public void setUserName(@NotNull String userName) {
        this.userName = userName;
    }

    public @NotNull String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(@NotNull String userPassword) {
        this.userPassword = userPassword;
    }
}
