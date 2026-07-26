package com.hotel.backend.repositories;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Integer> {

    Hotel getHotelByHotelName(String hotelName);
    List<Hotel> findByLocation_LocationName(String location);
}