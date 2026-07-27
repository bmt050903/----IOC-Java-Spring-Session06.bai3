package com.example.parkingmanagementsystem.services;

import com.example.parkingmanagementsystem.dto.VehicleCreateRequest;
import com.example.parkingmanagementsystem.dto.VehicleResponse;
import com.example.parkingmanagementsystem.responses.PageResponse;
import org.springframework.data.domain.Sort;

public interface VehicleService {

    VehicleResponse createVehicle(VehicleCreateRequest request);

    PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            String keyword
    );
}