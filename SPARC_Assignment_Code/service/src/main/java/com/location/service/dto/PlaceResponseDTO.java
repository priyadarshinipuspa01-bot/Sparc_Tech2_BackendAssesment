package com.location.service.dto;

public record PlaceResponseDTO(
        String name,
        String type,
        double lat,
        double lon
) {}
