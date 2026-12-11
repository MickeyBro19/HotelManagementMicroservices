package com.mickey.HotelManagementApplication.repository;

import com.mickey.HotelManagementApplication.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    Hotel findByNameIgnoreCase (String name);
    boolean existsByNameIgnoreCase(String name);

    List<Hotel> name(String name);
}
