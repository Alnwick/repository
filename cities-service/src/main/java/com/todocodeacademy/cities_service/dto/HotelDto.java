package com.todocodeacademy.cities_service.dto;

public record HotelDto(
        Long id,
        String name,
        int stars,
        Long city_id
) {
}
