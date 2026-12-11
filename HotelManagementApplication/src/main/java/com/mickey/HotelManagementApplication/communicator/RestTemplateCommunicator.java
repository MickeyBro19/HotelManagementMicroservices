package com.mickey.HotelManagementApplication.communicator;

import com.mickey.HotelManagementApplication.dto.RatingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RestTemplateCommunicator {
    private final RestTemplate restTemplate;
    @Value("${services.rating.base-url}")
    private String ratingServiceUrl;

    public Float getActualHotelRating(Long hotelId) {
        String url = ratingServiceUrl + "/ratings/hotel/" + hotelId;
        try {
            RatingResponse response = restTemplate.getForObject(url, RatingResponse.class);
            return response != null ? response.hotelActualRating() : null;
        } catch (HttpClientErrorException.NotFound exception) {
            return null;
        }
    }

}
