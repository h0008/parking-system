package com.example.parking.controller;

import com.example.parking.entity.Vehicle;
import com.example.parking.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepository;

    public VehicleController(VehicleRepository vehicleRepository) { this.vehicleRepository = vehicleRepository; }

    @GetMapping
    public List<Vehicle> list() { return vehicleRepository.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle create(@RequestBody Vehicle vehicle) {
        if (vehicleRepository.existsByLicensePlate(vehicle.getLicensePlate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return vehicleRepository.save(vehicle);
    }

    @GetMapping("/{id}")
    public Vehicle get(@PathVariable Long id) { return vehicleRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
}
