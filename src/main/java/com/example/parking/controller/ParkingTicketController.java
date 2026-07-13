package com.example.parking.controller;

import com.example.parking.entity.ParkingTicket;
import com.example.parking.entity.Vehicle;
import com.example.parking.entity.Zone;
import com.example.parking.repository.ParkingTicketRepository;
import com.example.parking.repository.VehicleRepository;
import com.example.parking.repository.ZoneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class ParkingTicketController {
    private final ParkingTicketRepository ticketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;

    public ParkingTicketController(ParkingTicketRepository ticketRepository, VehicleRepository vehicleRepository, ZoneRepository zoneRepository) {
        this.ticketRepository = ticketRepository;
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
    }

    @GetMapping
    public List<ParkingTicket> list() { return ticketRepository.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParkingTicket checkIn(@RequestBody ParkingTicket ticket) {
        Vehicle vehicle = vehicleRepository.findById(ticket.getVehicle().getId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST));
        Zone zone = zoneRepository.findById(ticket.getZone().getId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST));
        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    @PostMapping("/{id}/checkout")
    public ParkingTicket checkOut(@PathVariable Long id) {
        ParkingTicket ticket = ticketRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        ticket.setCheckOutTime(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }
}
