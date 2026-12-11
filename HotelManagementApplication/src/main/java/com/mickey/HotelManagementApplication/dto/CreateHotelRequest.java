package com.mickey.HotelManagementApplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateHotelRequest(
        @NotBlank(message = "Hotel name is required")
        @Size(min = 2, max = 25, message = "Size should be between 2 an 25 characters")
        String name,
        @NotBlank(message = "City is required")
        @Size(min = 2, max = 50, message = "Size should be between 2 an 50 characters")
        String city,

        String address
) {
}
