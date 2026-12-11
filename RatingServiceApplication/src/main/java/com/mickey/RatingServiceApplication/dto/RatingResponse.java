package com.mickey.RatingServiceApplication.dto;

public record RatingResponse(
        Long id,
        Long hotelId,
        Float hotelActualRating
) {}