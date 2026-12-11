package com.mickey.RatingServiceApplication.service;

import com.mickey.RatingServiceApplication.dto.CreateRatingRequest;
import com.mickey.RatingServiceApplication.dto.RatingResponse;
import com.mickey.RatingServiceApplication.entity.Rating;
import com.mickey.RatingServiceApplication.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;

    @Transactional
    public RatingResponse saveRating(CreateRatingRequest request) {
        Rating rating = ratingRepository.findByHotelId(request.hotelId()).orElseGet(() -> Rating.builder().hotelId(request.hotelId()).build());
        rating.setHotelActualRating(request.hotelActualRating());
        Rating savedRating = ratingRepository.save(rating);
        return toResponse(savedRating);
    }

    @Transactional(readOnly = true)
    public RatingResponse getRatingByHotelId(Long hotelId) {
        Rating rating = ratingRepository.findByHotelId(hotelId).orElseThrow(() -> new RuntimeException("Rating not found for hotel: " + hotelId));
        return toResponse(rating);
    }

    private RatingResponse toResponse(Rating rating) {
        return new RatingResponse(rating.getId(), rating.getHotelId(), rating.getHotelActualRating());
    }
}