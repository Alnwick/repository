package com.todocodeacademy.cities_service.controller;

import com.todocodeacademy.cities_service.dto.CityDto;
import com.todocodeacademy.cities_service.service.ICityService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cities")
public class CitiesController {

    private final ICityService cityService;

    public CitiesController(ICityService cityService){
        this.cityService = cityService;
    }

    @GetMapping("/hotels")
    public CityDto getCityAndHotels(@RequestParam String name, @RequestParam String country){

        return cityService.getCitiesHotels(name, country);
    }
}
