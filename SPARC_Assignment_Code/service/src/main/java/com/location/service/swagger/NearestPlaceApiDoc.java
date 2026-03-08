package com.location.service.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(summary = "Find nearest place")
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
                  "message": "Nearest place fetched successfully",
                  "data": {
                    "id": 2,
                    "name": "Police Station",
                    "type": "Emergency",
                    "lat": 12.9752,
                    "lon": 77.6051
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
                                        name = "Invalid coordinates",
                                        description = "Latitude and longitude out of range",
                                        value = """
                    {
                      "lat": -200,
                      "lon": 500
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
                        "lat": "Latitude must be between -90 and 90",
                        "lon": "Longitude must be between -180 and 180"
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
public @interface NearestPlaceApiDoc {}

