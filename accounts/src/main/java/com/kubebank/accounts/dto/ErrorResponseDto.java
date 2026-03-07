package com.kubebank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Schema(
        name = "ErrorResponse",
        description = "Data Transfer Object for API error response details"
)
@Data
@AllArgsConstructor
public class ErrorResponseDto {

    @Schema(description = "Path of the API endpoint that caused the error")
    private  String apiPath;

    @Schema(description = "HTTP status code representing the error")
    private HttpStatus errorCode;

    @Schema(description = "Detailed error message describing the cause of the error")
    private  String errorMessage;

    @Schema(description = "Timestamp indicating when the error occurred")
    private LocalDateTime errorTime;
}
