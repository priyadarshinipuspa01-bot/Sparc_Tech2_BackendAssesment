package com.location.service.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(summary = "Create a new place")
@ApiResponses({

        @ApiResponse(
                responseCode = "201",
                description = "Success",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                name = "Success",
                                value = """
                {
                  "status": 201,
                  "message": "Place created successfully",
                  "data": {
                    "name": "City Hospital",
                    "type": "Health",
                    "lat": 12.9716,
                    "lon": 77.5946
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
                                        name = "Empty name",
                                        description = "Name must not be blank",
                                        value = """
                    {
                      "name": "",
                      "type": "Health",
                      "lat": 12.97,
                      "lon": 77.59
                    }
                    """
                                ),
                                @ExampleObject(
                                        name = "Invalid Name Length",
                                        description = "Name must not exceed 100 characters.",
                                        value = """
                    {
                      "name": "XXXXX...more than 100 characters",
                      "type": "Health",
                      "lat": 12.97,
                      "lon": 77.59
                    }
                    """
                                ),
                                @ExampleObject(
                                        name = "Empty type",
                                        description = "Type must not be blank.",
                                        value = """
                    {
                      "name": "Capital Hospital",
                      "type": "",
                      "lat": 12.97,
                      "lon": 77.59
                    }
                    """
                                ),
                                @ExampleObject(
                                        name = "Invalid type Length",
                                        description = "Type must not exceed 50 characters.",
                                        value = """
                    {
                      "name": "Capital Hospital",
                      "type": "xxxxxxx.....more than 50 characters",
                      "lat": 12.97,
                      "lon": 77.59
                    }
                    """
                                ),

                                @ExampleObject(
                                        name = "Invalid latitude",
                                        description = "Latitude must be between -90 and 90",
                                        value = """
                    {
                      "name": "Hospital",
                      "type": "Health",
                      "lat": 200,
                      "lon": 77.59
                    }
                    """
                                ),
                                @ExampleObject(
                                        name = "Invalid longitude",
                                        description = "Longitude must be between -180 and 180",
                                        value = """
                    {
                      "name": "Hospital",
                      "type": "Health",
                      "lat": 12.97,
                      "lon": 200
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
                        "name": "Name must not be blank",
                        "type": "Type must not be blank",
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
public @interface CreatePlaceApiDoc {}
