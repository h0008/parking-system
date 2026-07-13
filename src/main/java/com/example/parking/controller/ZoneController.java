package com.example.parking.controller;

import com.example.parking.entity.Zone;
import com.example.parking.repository.ZoneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/zones")
public class ZoneController {
    private final ZoneRepository zoneRepository;

    public ZoneController(ZoneRepository zoneRepository) { this.zoneRepository = zoneRepository; }

    @GetMapping
    public List<Zone> list() { return zoneRepository.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Zone create(@RequestBody Zone zone) { return zoneRepository.save(zone); }

    @GetMapping("/{id}")
    public Zone get(@PathVariable Long id) { return zoneRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
}
