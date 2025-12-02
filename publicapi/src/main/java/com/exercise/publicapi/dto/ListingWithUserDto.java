package com.exercise.publicapi.dto;

public class ListingWithUserDto extends ListingDto {
    private UserDto user;

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}
