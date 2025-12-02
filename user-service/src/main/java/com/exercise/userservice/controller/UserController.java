package com.exercise.userservice.controller;

import com.exercise.userservice.dto.*;
import com.exercise.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public CreateUserResponseDto create(@Valid @ModelAttribute CreateUserRequestDto request) {
        return userService.createUser(request);
    }

    @GetMapping
    public GetUsersResponseDto getUsers(
            @RequestParam(defaultValue = "0") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        GetUsersRequestDto request = new GetUsersRequestDto();
        request.setPageNum(pageNum);
        request.setPageSize(pageSize);

        return userService.getUsers(request);
    }

    @GetMapping("/{id}")
    public GetUserResponseDto getById(@PathVariable Integer id) {
        UserDto userDto = userService.getUserById(id);

        GetUserResponseDto response = new GetUserResponseDto();
        response.setResult(true);
        response.setUser(userDto);

        return response;
    }
}