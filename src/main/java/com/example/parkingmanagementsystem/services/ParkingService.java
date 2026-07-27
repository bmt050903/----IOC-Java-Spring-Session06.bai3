package com.example.parkingmanagementsystem.services;

import com.example.parkingmanagementsystem.dto.TicketRequest;
import com.example.parkingmanagementsystem.dto.TicketResponse;

public interface ParkingService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

}