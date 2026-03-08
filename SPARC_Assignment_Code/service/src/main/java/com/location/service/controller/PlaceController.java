package com.location.service.controller;

import com.location.service.dto.*;
import com.location.service.model.Place;
import com.location.service.serviceimpl.PlaceService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.location.service.swagger.CreatePlaceApiDoc;
import com.location.service.swagger.NearbyPlacesApiDoc;
import com.location.service.swagger.NearestPlaceApiDoc;
import com.location.service.swagger.DistanceApiDoc;


import java.util.List;

@RestController
@RequestMapping("/api/places")
public class PlaceController {

    private final PlaceService service;

    public PlaceController(PlaceService service) {
        this.service = service;
    }

    // STORE LOCATION
    @PostMapping(value = "/add", produces = "application/json")
    @CreatePlaceApiDoc
    public ResponseEntity<com.location.service.dto.ApiResponse<PlaceResponseDTO>> addPlace(@Valid @RequestBody PlaceRequestDTO dto) {
        PlaceResponseDTO data = service.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new com.location.service.dto.ApiResponse<>(
                        HttpStatus.CREATED.value(),
                        "Place created successfully.",
                        data
                ));
    }


    @PostMapping(value = "/nearby", produces = "application/json")
    @NearbyPlacesApiDoc
    public ResponseEntity<com.location.service.dto.ApiResponse<List<PlaceResponseDTO>>> nearby(@Valid @RequestBody NearbyRequestDTO dto) {
        return ResponseEntity.ok(
                new com.location.service.dto.ApiResponse<>(
                        HttpStatus.OK.value(),
                        "Nearby places fetched successfully.",
                        service.findNearby(dto.lat(), dto.lon(), dto.radius())
                ));
    }

    // ✅ Nearest location (POST + RequestBody)
    @PostMapping(value = "/nearest", produces = "application/json")
    @NearestPlaceApiDoc
    public ResponseEntity<com.location.service.dto.ApiResponse<PlaceResponseDTO>> nearest(@Valid @RequestBody NearestRequestDTO dto) {
        return ResponseEntity.ok(
                new com.location.service.dto.ApiResponse<>(
                        HttpStatus.OK.value(),
                        "Nearest place fetched successfully.",
                        service.findNearest(dto.lat(), dto.lon())
                ));
    }


    // ✅ Distance calculation (POST + RequestBody)
    @PostMapping(value = "/distance", produces = "application/json")
    @DistanceApiDoc
    public ResponseEntity<com.location.service.dto.ApiResponse<DistanceResponseDTO>> distance(@Valid @RequestBody DistanceRequestDTO dto) {
        DistanceResponseDTO data =
                service.calculateDistanceWithUnits(
                        dto.lat1(), dto.lon1(),
                        dto.lat2(), dto.lon2());

        return ResponseEntity.ok(
                new com.location.service.dto.ApiResponse<>(
                        HttpStatus.OK.value(),
                        "Distance calculated successfully.",
                        data
                )
        );

    }
    @GetMapping(value = "/welcome")
    public String test() {
       return "Welcome to spring boot";

    }

}

