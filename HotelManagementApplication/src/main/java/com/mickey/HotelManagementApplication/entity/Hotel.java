package com.mickey.HotelManagementApplication.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table (name = "hotels")
public class Hotel {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, unique = true)
    private String name;

    @Column (nullable = false)
    private String city;

    private String address;

    @Column (nullable = false, name = "available")
    private boolean isAvailable;
}
