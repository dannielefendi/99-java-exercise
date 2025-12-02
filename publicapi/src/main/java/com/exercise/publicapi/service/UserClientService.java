package com.exercise.publicapi.service;

import com.exercise.publicapi.dto.CreateUserRequestDto;
import com.exercise.publicapi.dto.CreateUserResponseDto;
import com.exercise.publicapi.dto.GetUsersResponseDto;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.exercise.publicapi.dto.UserDto;
import com.exercise.publicapi.dto.GetUserResponseDto;

@Service
public class UserClientService {

    private final RestTemplate restTemplate;

    private static final String USER_API = "http://localhost:8082/users";

    public UserClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GetUsersResponseDto getUsers(int pageNum, int pageSize) {
        String url = "http://localhost:8082/users?pageNum=" + pageNum + "&pageSize=" + pageSize;

        GetUsersResponseDto response = restTemplate.getForObject(url, GetUsersResponseDto.class);

        return response;
    }

    public UserDto getUser(Integer userId) {
        String url = USER_API + "/" + userId;

        GetUserResponseDto response = restTemplate.getForObject(url, GetUserResponseDto.class);

        return response != null ? response.getUser() : null;
    }

    public CreateUserResponseDto createUser(CreateUserRequestDto request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateUserRequestDto> entity = new HttpEntity<>(request, headers);

        return restTemplate.postForObject(USER_API, entity, CreateUserResponseDto.class);
    }
}
