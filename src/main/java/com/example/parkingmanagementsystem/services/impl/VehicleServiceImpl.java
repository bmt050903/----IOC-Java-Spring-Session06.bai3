package com.example.parkingmanagementsystem.services.impl;

import com.example.parkingmanagementsystem.dto.VehicleCreateRequest;
import com.example.parkingmanagementsystem.dto.VehicleResponse;
import com.example.parkingmanagementsystem.models.Vehicle;
import com.example.parkingmanagementsystem.repositories.VehicleRepository;
import com.example.parkingmanagementsystem.responses.PageResponse;
import com.example.parkingmanagementsystem.services.VehicleService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getType());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return new VehicleResponse(
                savedVehicle.getId(),
                savedVehicle.getLicensePlate(),
                savedVehicle.getColor(),
                savedVehicle.getType()
        );
    }

    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            String keyword
    ) {

        if (page < 0) {
            page = 0;
        }

        Sort sort;

        if (sortBy == null || sortBy.isBlank() || direction == null) {
            sort = Sort.unsorted();
        } else {
            sort = Sort.by(direction, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        System.out.println("keyword = [" + keyword + "]");

        Page<VehicleResponse> vehiclePage =
                vehicleRepository.findAllByKeyword(keyword, pageable);

        return new PageResponse<>(
                vehiclePage.getContent(),
                vehiclePage.getNumber(),
                vehiclePage.getSize(),
                vehiclePage.getTotalElements(),
                vehiclePage.getTotalPages(),
                vehiclePage.isLast()
        );
    }
}