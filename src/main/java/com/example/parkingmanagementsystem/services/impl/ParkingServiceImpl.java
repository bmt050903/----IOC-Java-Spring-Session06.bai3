package com.example.parkingmanagementsystem.services.impl;

import com.example.parkingmanagementsystem.dto.TicketRequest;
import com.example.parkingmanagementsystem.dto.TicketResponse;
import com.example.parkingmanagementsystem.models.ParkingTicket;
import com.example.parkingmanagementsystem.models.Vehicle;
import com.example.parkingmanagementsystem.models.Zone;
import com.example.parkingmanagementsystem.repositories.ParkingTicketRepository;
import com.example.parkingmanagementsystem.repositories.VehicleRepository;
import com.example.parkingmanagementsystem.repositories.ZoneRepository;
import com.example.parkingmanagementsystem.services.ParkingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ParkingServiceImpl implements ParkingService {

    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;

    public ParkingServiceImpl(
            ParkingTicketRepository parkingTicketRepository,
            VehicleRepository vehicleRepository,
            ZoneRepository zoneRepository
    ) {
        this.parkingTicketRepository = parkingTicketRepository;
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
    }

    @Override
    @Transactional
    public TicketResponse checkIn(TicketRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() ->
                        new RuntimeException("Zone not found"));

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();

        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        parkingTicketRepository.save(ticket);
        zoneRepository.save(zone);

        return new TicketResponse(
                ticket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    @Transactional
    public TicketResponse checkOut(Long vehicleId) {

        ParkingTicket ticket = parkingTicketRepository
                .findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                .orElseThrow(() -> new RuntimeException("Parking ticket not found"));

        ticket.setCheckOutTime(LocalDateTime.now());

        Zone zone = ticket.getZone();

        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);

        zoneRepository.save(zone);

        parkingTicketRepository.save(ticket);

        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                ticket.getZone().getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }
}