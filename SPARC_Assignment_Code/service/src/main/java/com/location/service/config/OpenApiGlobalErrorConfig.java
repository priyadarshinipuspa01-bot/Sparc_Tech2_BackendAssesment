package com.location.service.config;

import com.location.service.swagger.SwaggerExamples;
import io.swagger.v3.oas.models.media.*;
import io.swagger.v3.oas.models.responses.*;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.examples.Example;


@Configuration
public class OpenApiGlobalErrorConfig {

    @Bean
    public OpenApiCustomizer globalErrorResponsesCustomizer() {
        return openApi -> openApi.getPaths().values().forEach(path ->
                path.readOperations().forEach(operation -> {

                    operation.getResponses().putIfAbsent(
                            "400",
                            new ApiResponse()
                                    .description("Validation error")
                                    .content(jsonContent(SwaggerExamples.VALIDATION_ERROR))
                    );

                    operation.getResponses().putIfAbsent(
                            "500",
                            new ApiResponse()
                                    .description("Internal server error")
                                    .content(jsonContent(SwaggerExamples.INTERNAL_ERROR))
                    );
                })
        );
    }

    private Content jsonContent(String example) {
        MediaType mediaType = new MediaType();
        mediaType.addExamples(
                "example",
                new Example().value(example)
        );

        Content content = new Content();
        content.addMediaType("application/json", mediaType);
        return content;
    }
}
