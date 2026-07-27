package com.example.parkingmanagementsystem.dto;

import com.example.parkingmanagementsystem.models.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse {

    private Long id;
    private String licensePlate;
    private String color;
    private VehicleType vehicleType;
}