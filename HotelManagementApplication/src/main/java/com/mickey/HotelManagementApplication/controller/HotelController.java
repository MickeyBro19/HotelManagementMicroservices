package com.mickey.HotelManagementApplication.controller;

import com.mickey.HotelManagementApplication.dto.CreateHotelRequest;
import com.mickey.HotelManagementApplication.dto.HotelResponse;
import com.mickey.HotelManagementApplication.dto.UpdateHotelRequest;
import com.mickey.HotelManagementApplication.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hotels")
public class HotelController {
    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelResponse> createHotel(@RequestBody @Valid CreateHotelRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.createHotel(request));
    }

    @GetMapping("/all")
    public ResponseEntity<List<HotelResponse>> getAllHotels(){
        return ResponseEntity.status(HttpStatus.FOUND).body(hotelService.getAllHotels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelResponse> getHotelById(@PathVariable Long id) {
        HotelResponse hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(hotel);
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<HotelResponse> getHotelByName(@PathVariable String name) {
        HotelResponse hotel = hotelService.getHotelByName(name);
        return ResponseEntity.ok(hotel);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelResponse> updateHotel(@PathVariable Long id,@RequestBody @Valid UpdateHotelRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(hotelService.updateHotel(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id){
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }
}
