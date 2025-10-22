package com.example.hotelmanagementservice.dto;

import com.example.hotelmanagementservice.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {
    private Long id;
    private String number;
    private double pricePerNight;
    private boolean available;
    private RoomType type;
    private Long hotelId;
}
