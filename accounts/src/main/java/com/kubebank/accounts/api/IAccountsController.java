package com.kubebank.accounts.api;

import com.kubebank.accounts.dto.CustomerDto;
import com.kubebank.accounts.dto.ErrorResponseDto;
import com.kubebank.accounts.dto.ResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Accounts API",
        description = "API for managing customer accounts in Kubebank"
)
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
public interface IAccountsController {

    @Operation(
            summary = "Create a new customer account",
            description = "Creates a new customer account using the given customer details"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Account created successfully"
    )
    @PostMapping("/create")
    ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto);


    @Operation(
            summary = "Fetch customer account details",
            description = "Fetch account details using mobile number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account details fetched successfully"
    )
    @GetMapping("/fetch")
    ResponseEntity<CustomerDto> fetchAccountDetails(
            @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be a 10-digit number")
            @RequestParam String mobileNumber
    );


    @Operation(
            summary = "Update customer account details",
            description = "Update an existing customer account"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Account updated successfully"),
            @ApiResponse(responseCode = "417", description = "Expectation failed"),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(
                            schema =@Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PutMapping("/update")
    ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto);


    @Operation(
            summary = "Delete customer account",
            description = "Delete account using mobile number"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Account deleted successfully"),
            @ApiResponse(responseCode = "417", description = "Expectation failed"),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(
                            schema =@Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @DeleteMapping("/delete")
    ResponseEntity<ResponseDto> deleteAccount(
            @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be a 10-digit number")
            @RequestParam String mobileNumber
    );
}