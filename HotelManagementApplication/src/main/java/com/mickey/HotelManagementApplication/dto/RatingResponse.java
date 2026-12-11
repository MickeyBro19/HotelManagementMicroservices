package com.mickey.HotelManagementApplication.dto;

public record RatingResponse(
        Long id,
        Long hotelId,
        Float hotelActualRating
) {}