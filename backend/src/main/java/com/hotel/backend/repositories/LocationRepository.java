package com.hotel.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.backend.entities.Location;

public interface LocationRepository extends JpaRepository<Location, Integer> {
    Location findLocationByLocationName(String locationName);
}
