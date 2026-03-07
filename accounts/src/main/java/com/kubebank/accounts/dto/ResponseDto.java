package com.kubebank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Schema(
        name = "Response",
        description = "Data Transfer Object for API response details"
)
@Data
@AllArgsConstructor
public class ResponseDto {

    @Schema(
            description = "Status code of the API response",
            example = "200"
    )
    private String statusCode;

    @Schema(
            description = "Status message of the API response",
            example = "Request processed successfully"
    )
    private String statusMsg;
}
