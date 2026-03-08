package com.location.service.swagger;

import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(summary = "Calculate distance")
@ApiResponses({

        @ApiResponse(
                responseCode = "200",
                description = "Success",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                name = "Success",
                                value = """
                {
                  "status": 200,
                  "message": "Distance calculated successfully",
                  "data": {
                    "distanceMeters": 1206.82,
                    "distanceKilometers": 1.21
                  }
                }
                """
                        )
                )
        ),

        @ApiResponse(
                responseCode = "400",
                description = "Validation error",
                content = @Content(
                        mediaType = "application/json",
                        examples = {

                                @ExampleObject(
                                        name = "Invalid latitude",
                                        description = "Latitude must be between -90 and 90",
                                        value = """
                    {
                      "lat1": 120,
                      "lon1": 77,
                      "lat2": 12,
                      "lon2": 77
                    }
                    """
                                ),

                                @ExampleObject(
                                        name = "Invalid longitude",
                                        description = "Longitude must be between -180 and 180",
                                        value = """
                    {
                      "lat1": 12,
                      "lon1": 200,
                      "lat2": 12,
                      "lon2": 77
                    }
                    """
                                ),

                                @ExampleObject(
                                        name = "Validation error response",
                                        description = "Actual API response when validation fails",
                                        value = """
                    {
                      "status": 400,
                      "message": "Validation failed",
                      "data": {
                        "lat1": "Latitude must be between -90 and 90",
                        "lon1": "Longitude must be between -180 and 180"
                      }
                    }
                    """
                                )
                        }
                )
        ),

        @ApiResponse(
                responseCode = "500",
                description = "Internal server error",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                name = "Internal error",
                                value = """
                {
                  "status": 500,
                  "message": "Internal server error",
                  "data": null
                }
                """
                        )
                )
        )
})
public @interface DistanceApiDoc {}
