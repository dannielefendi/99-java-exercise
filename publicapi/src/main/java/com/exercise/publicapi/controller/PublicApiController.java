package com.exercise.publicapi.controller;

import com.exercise.publicapi.dto.*;
import com.exercise.publicapi.service.ListingClientService;
import com.exercise.publicapi.service.UserClientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public-api")
public class PublicApiController {

    private final ListingClientService listingClientService;
    private final UserClientService userClientService;

    public PublicApiController(ListingClientService listingClientService,
                               UserClientService userClientService) {
        this.listingClientService = listingClientService;
        this.userClientService = userClientService;
    }

    @GetMapping("/listings")
    public GetListingsResponseDto getListings(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Integer userId
    ) {
        GetListingsResponseDto response = listingClientService.getListings(pageNum, pageSize, userId);

        response.getListings().forEach(listing -> {
            UserDto user = userClientService.getUser(listing.getUserId());
            listing.setUser(user);
        });

        return response;
    }


    @PostMapping("/listings")
    public CreateListingResponseDto createListing(
            @RequestBody CreateListingRequestDto request
    ) {
        return listingClientService.createListing(request);
    }

    @GetMapping("/users")
    public GetUsersResponseDto getUsers(
            @RequestParam(defaultValue = "0") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return userClientService.getUsers(pageNum, pageSize);
    }

    @PostMapping("/users")
    public CreateUserResponseDto createUser(@ModelAttribute CreateUserRequestDto request) {
        return userClientService.createUser(request);
    }

}
