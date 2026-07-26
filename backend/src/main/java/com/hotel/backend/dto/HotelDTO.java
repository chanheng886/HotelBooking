package com.hotel.backend.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HotelDTO {
    private Integer id;
    private String hotelName;
    private String locationName;
    private Integer totalRoom;
    private String imageUrl;
}   