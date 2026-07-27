package com.example.parkingmanagementsystem.controllers;

import com.example.parkingmanagementsystem.dto.TicketRequest;
import com.example.parkingmanagementsystem.dto.TicketResponse;
import com.example.parkingmanagementsystem.responses.ApiResponse;
import com.example.parkingmanagementsystem.services.ParkingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    // CHECK-IN
    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(
            @RequestBody TicketRequest request
    ) {

        TicketResponse response = parkingService.checkIn(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Vehicle checked in successfully",
                                response
                        )
                );
    }

    // CHECK-OUT
    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(
            @PathVariable Long vehicleId
    ) {

        TicketResponse response = parkingService.checkOut(vehicleId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Vehicle checked out successfully",
                        response
                )
        );
    }
}