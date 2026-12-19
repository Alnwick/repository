package com.todocodeacademy.cities_service.service;

import com.todocodeacademy.cities_service.dto.CityDto;

public interface ICityService {

    CityDto getCitiesHotels(String name, String country);
}
