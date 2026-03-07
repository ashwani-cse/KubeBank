package com.kubebank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Schema(
        name = "Customer",
        description = "Data Transfer Object for Customer details"
)
@Data
public class CustomerDto {

    @Schema(
        description = "Name of the customer",
        example = "John Doe"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min = 3, max = 30, message = "Name must be between 3 and 30 characters")
    private String name;

    @Schema(
        description = "Email address of the customer",
        example = "john-doe@xyz.com"
    )
    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email should be valid")
    private String email;

        @Schema(
            description = "Mobile number of the customer",
            example = "1234567890"
        )
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be a 10-digit")
    private String mobileNumber;

    @Schema(
        description = "Account details of the customer"
    )
    private AccountsDto accountsDto;
}
