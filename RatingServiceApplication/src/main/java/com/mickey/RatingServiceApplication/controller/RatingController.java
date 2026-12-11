package com.mickey.RatingServiceApplication.controller;

import com.mickey.RatingServiceApplication.dto.CreateRatingRequest;
import com.mickey.RatingServiceApplication.dto.RatingResponse;
import com.mickey.RatingServiceApplication.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingResponse> saveRating(@Valid @RequestBody CreateRatingRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(ratingService.saveRating(request));
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<RatingResponse> getRatingByHotelId(@PathVariable Long hotelId) {
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }
}