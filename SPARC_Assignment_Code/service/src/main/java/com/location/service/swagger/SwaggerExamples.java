package com.location.service.swagger;

public class SwaggerExamples {

    public static final String VALIDATION_ERROR = """
        {
          "status": 400,
          "message": "Validation failed",
          "data": {
            "lat": "Latitude must be between -90 and 90"
          }
        }
        """;

    public static final String INTERNAL_ERROR = """
        {
          "status": 500,
          "message": "Internal server error",
          "data": null
        }
        """;
}
