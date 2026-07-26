package com.hotel.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateHotelRequest {
    private String hotelName;
    private Integer locationId;
    private Integer totalRoom;
    private String imageUrl;
}
