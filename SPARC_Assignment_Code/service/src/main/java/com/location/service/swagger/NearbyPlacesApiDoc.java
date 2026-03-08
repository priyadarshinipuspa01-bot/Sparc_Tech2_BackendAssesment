package com.location.service.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(summary = "Find nearby places")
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
                  "message": "Nearby places fetched successfully",
                  "data": [
                            {
                                "name": "Hospital",
                                "type": "Health",
                                "lat": 12.97,
                                "lon": 77.59
                            },
                            {
                                "name": "Central Police Station",
                                "type": "Emergency",
                                "lat": 12.9752,
                                "lon": 77.6051
                            },
                            {
                                "name": "Orion Mall",
                                "type": "Commercial",
                                "lat": 12.9855,
                                "lon": 77.5533
                            }
                  ]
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
                      "lat": 120,
                      "lon": 77.59,
                      "radius": 5000
                    }
                    """
                                ),
                                @ExampleObject(
                                        name = "Invalid longitude",
                                        description = "Longitude must be between -180 and 180",
                                        value = """
                    {
                      "lat": 12,
                      "lon": 190,
                      "radius": 5000
                    }
                    """
                                ),

                                @ExampleObject(
                                        name = "Invalid radius",
                                        description = "Radius must be greater than 0",
                                        value = """
                    {
                      "lat": 12.97,
                      "lon": 77.59,
                      "radius": -10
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
                        "lat": "Latitude must be <= 90",
                        "lon": "Longitude must be between -180 and 180",
                        "radius": "Radius must be greater than 0"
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
public @interface NearbyPlacesApiDoc {}
