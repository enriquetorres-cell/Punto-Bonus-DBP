package com.example.pc1_practica.controller;

import com.example.pc1_practica.dto.*;
import com.example.pc1_practica.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @PostMapping("/flights/create")
    public ResponseEntity<FlightResponseDto> createFlight(@Valid @RequestBody RequestFlightDto dto) {
        FlightResponseDto response = flightService.createFlight(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/flights/{id}")
    public ResponseEntity<FlightResponseDto> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    @GetMapping("/flights/search")
    public ResponseEntity<List<FlightResponseDto>> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

        List<FlightResponseDto> results = flightService.searchFlights(flightNumber, airlineName, startDate, endDate);
        return ResponseEntity.ok(results);
    }
}
