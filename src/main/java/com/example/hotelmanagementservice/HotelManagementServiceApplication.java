package com.example.hotelmanagementservice;

import com.example.hotelmanagementservice.entity.Hotel;
import com.example.hotelmanagementservice.entity.Room;
import com.example.hotelmanagementservice.repository.HotelRepository;
import com.example.hotelmanagementservice.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HotelManagementServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelManagementServiceApplication.class, args);
    }

    // CommandLineRunner для инициализации тестовых данных
    @Bean
    public CommandLineRunner initData(HotelRepository hotelRepo, RoomRepository roomRepo) {
        return args -> {
            // Создаём отель
            Hotel hotel = Hotel.builder()
                    .name("Grand Hotel")
                    .city("Berlin")
                    .address("Alexanderplatz 1")
                    .build();
            hotelRepo.save(hotel);

            // Создаём комнаты
            Room room1 = Room.builder()
                    .number("101")
                    .type(Room.RoomType.STANDARD) // <--- исправлено
                    .pricePerNight(120.0)
                    .available(true)
                    .hotel(hotel)
                    .build();

            Room room2 = Room.builder()
                    .number("102")
                    .type(Room.RoomType.DELUXE) // <--- исправлено
                    .pricePerNight(180.0)
                    .available(true)
                    .hotel(hotel)
                    .build();

            roomRepo.saveAll(List.of(room1, room2));
        };
    }
}
