package com.exercise.publicapi.service;

import com.exercise.publicapi.dto.CreateListingRequestDto;
import com.exercise.publicapi.dto.CreateListingResponseDto;
import com.exercise.publicapi.dto.GetListingsResponseDto;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class ListingClientService {

    private final RestTemplate restTemplate;

    private static final String LISTING_API = "http://localhost:8081/listings";

    public ListingClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GetListingsResponseDto getListings(int pageNum, int pageSize, Integer userId) {

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(LISTING_API)
                .queryParam("pageNum", pageNum)
                .queryParam("pageSize", pageSize);

        if (userId != null) {
            builder.queryParam("userId", userId);
        }

        return restTemplate.getForObject(builder.toUriString(), GetListingsResponseDto.class);
    }

    public CreateListingResponseDto createListing(CreateListingRequestDto request) {

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("userId", request.getUserId().toString());
        form.add("listingType", request.getListingType());
        form.add("price", request.getPrice().toString());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        return restTemplate.postForObject(LISTING_API, entity, CreateListingResponseDto.class);
    }
}
