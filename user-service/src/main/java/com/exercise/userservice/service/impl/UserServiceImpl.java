package com.exercise.userservice.service.impl;

import com.exercise.userservice.dto.*;
import com.exercise.userservice.entity.User;
import com.exercise.userservice.repository.UserRepository;
import com.exercise.userservice.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public CreateUserResponseDto createUser(CreateUserRequestDto request) {

        long now = System.currentTimeMillis();

        User user = new User();
        user.setName(request.getName());
        user.setPassword(request.getPassword());
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        userRepository.save(user);

        UserDto dto = toDto(user);

        CreateUserResponseDto response = new CreateUserResponseDto();
        response.setResult(true);
        response.setUser(dto);

        return response;
    }

    @Override
    public GetUsersResponseDto getUsers(GetUsersRequestDto request) {

        PageRequest pageRequest = PageRequest.of(
                request.getPageNum(),
                request.getPageSize(),
                Sort.by("createdAt").descending()
        );

        List<User> users = userRepository.findAll(pageRequest).getContent();

        List<UserDto> dtos = users.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        GetUsersResponseDto response = new GetUsersResponseDto();
        response.setResult(true);
        response.setUsers(dtos);

        return response;
    }

    @Override
    public UserDto getUserById(Integer id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return toDto(user);
    }

    private UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }
}
