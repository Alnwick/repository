package com.todocodeacademy.cities_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class CityDto{

    private Long city_id;

    private String name;
    private String continent;
    private String country;
    private String state;
    private List<HotelDto> hotelList;
}
