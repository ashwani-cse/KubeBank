package com.kubebank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Schema(
        name = "Accounts",
        description = "Data Transfer Object for Account details"
)
@Data
public class AccountsDto {

    @Schema(
            description = "Account number of the customer",
            example = "1234567890"
    )
    @NotEmpty(message = "Account number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be a 10-digit")
    private Long accountNumber;

    @Schema(
            description = "Account type of the customer",
            example = "Savings"
    )
    @NotEmpty(message = "Account type cannot be null or empty")
    private String accountType;

    @Schema(
            description = "Branch address of the customer",
            example = "123 Main St, Anytown, USA"
    )
    @NotEmpty(message = "Branch address cannot be null or empty")
    private String branchAddress;

}
