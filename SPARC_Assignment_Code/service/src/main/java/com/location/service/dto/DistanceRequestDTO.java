package com.location.service.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record DistanceRequestDTO(

        @Schema(
                description = "Latitude of reference point",
                example = "12.9716",
                minimum = "-90",
                maximum = "90"
        )
        @DecimalMin(value = "-90.0", message = "Latitude one must be >= -90")
        @DecimalMax(value = "90.0", message = "Latitude one must be <= 90")
        double lat1,

        @Schema(
                description = "Longitude of reference point",
                example = "77.5946",
                minimum = "-180",
                maximum = "180"
        )
        @DecimalMin(value = "-180.0", message = "Longitude one must be >= -180")
        @DecimalMax(value = "180.0", message = "Longitude one must be <= 180")
        double lon1,

        @Schema(
                description = "Latitude of reference point",
                example = "12.9716",
                minimum = "-90",
                maximum = "90"
        )
        @DecimalMin(value = "-90.0", message = "Latitude two must be >= -90")
        @DecimalMax(value = "90.0", message = "Latitude two must be <= 90")
        double lat2,

        @Schema(
                description = "Longitude of reference point",
                example = "77.5946",
                minimum = "-180",
                maximum = "180"
        )
        @DecimalMin(value = "-180.0", message = "Longitude two must be >= -180")
        @DecimalMax(value = "180.0", message = "Longitude two must be <= 180")
        double lon2
) {}

