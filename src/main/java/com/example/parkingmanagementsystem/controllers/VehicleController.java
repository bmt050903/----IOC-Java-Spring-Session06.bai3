package com.example.parkingmanagementsystem.controllers;

import com.example.parkingmanagementsystem.dto.VehicleCreateRequest;
import com.example.parkingmanagementsystem.dto.VehicleResponse;
import com.example.parkingmanagementsystem.responses.ApiResponse;
import com.example.parkingmanagementsystem.responses.PageResponse;
import com.example.parkingmanagementsystem.services.VehicleService;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(
            @RequestBody VehicleCreateRequest request
    ) {

        VehicleResponse vehicle = vehicleService.createVehicle(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Vehicle created successfully",
                        vehicle
                ));
    }

    // GET ALL (Paging + Sort + Keyword)
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getVehicles(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) Sort.Direction direction,
            @RequestParam(required = false) String keyword

    ) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Vehicles fetched successfully",
                        vehicleService.getPagedVehicles(
                                page,
                                size,
                                sortBy,
                                direction,
                                keyword
                        )
                )
        );
    }
}