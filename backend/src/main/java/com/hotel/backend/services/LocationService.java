package com.hotel.backend.services;
import java.util.List;
import org.springframework.stereotype.Service;
import com.hotel.backend.dto.LocationDTO;
import com.hotel.backend.entities.Location;
import com.hotel.backend.repositories.LocationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LocationService {
    private final LocationRepository locationRepository;

    public List<LocationDTO> getAllLocation(){
        return locationRepository.findAll().stream().map(location ->{
            LocationDTO dto = new LocationDTO();
            dto.setId(location.getId());
            dto.setLocationName(location.getLocationName());
            dto.setImageUrl(location.getImageUrl());
            return dto;
        }).toList();
    }

    public LocationDTO getLocationById(Integer id){
        Location location = locationRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find location"));

        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setLocationName(location.getLocationName());
        dto.setImageUrl(location.getImageUrl());
        
        return dto;
    }

    public LocationDTO getLocationByName(String name){
        Location location = locationRepository.findLocationByLocationName(name);

        if(location == null){
            throw new RuntimeException("Can not find location name");
        }

        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setLocationName(location.getLocationName());
        dto.setImageUrl(location.getImageUrl());
        return dto;
    }
}