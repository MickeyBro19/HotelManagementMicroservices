package com.mickey.RatingServiceApplication.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateRatingRequest(

        @NotNull
        @Positive
        Long hotelId,

        @NotNull
        @DecimalMin("0.0")
        @DecimalMax("5.0")
        Float hotelActualRating

) {
}