package com.mickey.HotelManagementApplication.service;

import com.mickey.HotelManagementApplication.communicator.RestTemplateCommunicator;
import com.mickey.HotelManagementApplication.dto.CreateHotelRequest;
import com.mickey.HotelManagementApplication.dto.HotelResponse;
import com.mickey.HotelManagementApplication.dto.UpdateHotelRequest;
import com.mickey.HotelManagementApplication.entity.Hotel;
import com.mickey.HotelManagementApplication.repository.HotelRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final RestTemplateCommunicator communicator;

    private HotelResponse toMapper(Hotel hotel, Float rating) {
        return new HotelResponse(hotel.getId(), hotel.getName(), hotel.getCity(), hotel.getAddress(), rating, hotel.isAvailable());
    }


    @Transactional(readOnly = true)
    public List<HotelResponse> getAllHotels() {
        return hotelRepository.findAll().stream().map(hotel -> toMapper(hotel, communicator.getActualHotelRating(hotel.getId()))).toList();
    }

    @Transactional
    public HotelResponse createHotel(CreateHotelRequest request) {
        if (hotelRepository.existsByNameIgnoreCase(request.name())) throw new RuntimeException("Hotel already Exists");
        Hotel hotel = Hotel.builder().name(request.name().trim()).city(request.city().trim()).address(request.address()).isAvailable(true).build();

        return toMapper(hotelRepository.save(hotel), null);
    }

    public HotelResponse updateHotel(Long id, @Valid UpdateHotelRequest request) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new RuntimeException("Hotel Not Found"));
        hotel.setCity(request.city());
        hotel.setAddress(request.address());

        return toMapper(hotelRepository.save(hotel), null);
    }

    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new RuntimeException("Hotel Not Found"));
        hotelRepository.delete(hotel);
    }

    public HotelResponse getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new RuntimeException("Hotel not found"));
        Float rating = communicator.getActualHotelRating(id);
        return toMapper(hotel, rating);
    }

    public HotelResponse getHotelByName(String name) {
        Hotel hotel = hotelRepository.findByNameIgnoreCase(name);
        if (hotel == null) {
            throw new RuntimeException("Hotel not found");
        }
        Float rating = communicator.getActualHotelRating(hotel.getId());
        return toMapper(hotel, rating);
    }
}
