package com.hotel.backend.controllers;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.backend.dto.CreateHotelRequest;
import com.hotel.backend.dto.HotelDTO;
import com.hotel.backend.services.HotelService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/hotels")
@RequiredArgsConstructor
public class HotelController {
    // private final JdbcTemplate jdbcTemplate;
    // @GetMapping("/hotels")
    // public Map<String, Object> getAllHotel(){
    //    String sql = "SELECT * FROM tb_hotels";
       
    //    List<Map<String, Object>> data = jdbcTemplate.queryForList(sql);
    //    Map<String, Object> response = new HashMap<>();

    //    response.put("status", "success");
    //    response.put("data", data);

    //    return response;
    // }
    // @GetMapping("/hotel-location")
    // public Map<String, Object> getAllLocation(){
    //     String sql = "SELECT * FROM tb_hotel_location";
        
    //     List<Map<String, Object>> data = jdbcTemplate.queryForList(sql);
    //     Map<String, Object> response = new HashMap<>();
    //     response.put("status", "success");
    //     response.put("data", data);

    //     return response;
    // }
    private final HotelService hotelService;

    @GetMapping
    public List<HotelDTO> getAllHotels(){
        return hotelService.getAllHotels();
    }

    @GetMapping("/id/{id}")
    public HotelDTO getHotelById(@PathVariable Integer id){
        return hotelService.getHotelById(id);
    }

    @GetMapping("/name/{hotelName}")
    public HotelDTO getHotelByHotelName(@PathVariable String hotelName){
        return hotelService.getHotelByHotelName(hotelName);
    }

    @GetMapping("location/{locationName}")
    public List<HotelDTO> getHotelByLocationName(@PathVariable String locationName){
        return hotelService.getHotelByLocationName(locationName);
    }

    @PostMapping
    public ResponseEntity<HotelDTO> createHotel(@RequestBody CreateHotelRequest request){
        HotelDTO created = hotelService.creatHotel(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }   

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotelById(@PathVariable Integer id){
        hotelService.deleteHotel(id);

        return ResponseEntity.noContent().build();
    }

}
