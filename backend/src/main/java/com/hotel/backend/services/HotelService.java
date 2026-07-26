package com.hotel.backend.services;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.backend.dto.CreateHotelRequest;
import com.hotel.backend.dto.HotelDTO;
import com.hotel.backend.entities.Hotel;
import com.hotel.backend.entities.Location;
import com.hotel.backend.repositories.HotelRepository;
import com.hotel.backend.repositories.LocationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final LocationRepository locationRepository;

    public List<HotelDTO> getAllHotels(){
        return hotelRepository.findAll().stream().map(hotel ->{
            HotelDTO dto = new HotelDTO();
            dto.setId(hotel.getId());
            dto.setHotelName(hotel.getHotelName());
            dto.setLocationName(hotel.getLocation().getLocationName());
            dto.setTotalRoom(hotel.getTotalRoom());
            dto.setImageUrl(hotel.getImageUrl());
            return dto;
        }).toList();
    }

    public HotelDTO creatHotel(CreateHotelRequest request){
        Location location = locationRepository.findById(request.getLocationId()).orElseThrow(() -> new RuntimeException("Can Not Find Location"));
        
        Hotel hotel = Hotel.builder()
        .hotelName(request.getHotelName())
        .location(location)
        .totalRoom(request.getTotalRoom())
        .imageUrl(request.getImageUrl()).build();

        Hotel saved = hotelRepository.save(hotel);

        return HotelDTO.builder()
            .id(saved.getId())
            .hotelName(saved.getHotelName())
            .locationName(saved.getLocation().getLocationName())
            .totalRoom(saved.getTotalRoom())
            .imageUrl(saved.getImageUrl()).build();
    }

    public void  deleteHotel(Integer id){
         if(!hotelRepository.existsById(id)){
            throw new RuntimeException("Hotel Not Found");
         }
        hotelRepository.deleteById(id);
    }

    public HotelDTO getHotelById(Integer id){
        Hotel hotels = hotelRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find hotel"));
        
        HotelDTO dto = new HotelDTO();
        dto.setId(hotels.getId());

        dto.setHotelName(hotels.getHotelName());
        dto.setLocationName(hotels.getLocation().getLocationName());
        dto.setTotalRoom(hotels.getTotalRoom());
        dto.setImageUrl(hotels.getImageUrl());

        return dto;
    }

    public HotelDTO getHotelByHotelName(String hotelName){
        Hotel hotels = hotelRepository.getHotelByHotelName(hotelName);

        if(hotels == null){
            throw new RuntimeException("Hotel Not Found!!");
        }

        HotelDTO dto = new HotelDTO();

        dto.setHotelName(hotels.getHotelName());
        dto.setLocationName(hotels.getLocation().getLocationName());
        dto.setTotalRoom(hotels.getTotalRoom());
        dto.setImageUrl(hotels.getImageUrl());

        return dto;
    }

    public List<HotelDTO> getHotelByLocationName(String locationName){
        List<Hotel> hotels = hotelRepository.findByLocation_LocationName(locationName);

        if(hotels.isEmpty()){
            throw new RuntimeException("Can Not Find Hotel");
        }

        List<HotelDTO> result = new ArrayList<>();

        for(Hotel hotel : hotels){
            HotelDTO dto = HotelDTO.builder()
            .id(hotel.getId())
            .hotelName(hotel.getHotelName())
            .locationName(hotel.getLocation().getLocationName())
            .totalRoom(hotel.getTotalRoom())
            .imageUrl(hotel.getImageUrl()).build();
            result.add(dto);
        }
        return result;        
    }

    
}
