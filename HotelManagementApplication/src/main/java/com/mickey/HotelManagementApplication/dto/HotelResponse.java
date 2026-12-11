package com.mickey.HotelManagementApplication.dto;

public record HotelResponse (
        Long id,
        String name,
        String city,
        String address,
        Float rating,
        boolean available
){
}
