package com.exercise.userservice.service;

import com.exercise.userservice.dto.*;

public interface UserService {

    CreateUserResponseDto createUser(CreateUserRequestDto request);

    GetUsersResponseDto getUsers(GetUsersRequestDto request);

    UserDto getUserById(Integer id);
}
