package com.hotel.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.backend.dto.LocationDTO;
import com.hotel.backend.services.LocationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/location")
@RequiredArgsConstructor
public class LocationController {
    private final LocationService locationService;

    @GetMapping
    public List<LocationDTO> getAllLocation(){
        return locationService.getAllLocation();
    }

    @GetMapping("/id/{id}")
    public LocationDTO getLocationById(@PathVariable Integer id){
        return locationService.getLocationById(id);
    }

    @GetMapping("/name/{name}")
    public LocationDTO getLocationByName(@PathVariable String name){
        return locationService.getLocationByName(name);
    }
}
