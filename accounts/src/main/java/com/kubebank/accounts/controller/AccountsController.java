package com.kubebank.accounts.controller;

import com.kubebank.accounts.api.IAccountsController;
import com.kubebank.accounts.constants.AccountsConstants;
import com.kubebank.accounts.dto.CustomerDto;
import com.kubebank.accounts.dto.ResponseDto;
import com.kubebank.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@Validated
public class AccountsController implements IAccountsController {

    private final IAccountsService accountsService;

    @Override
    public ResponseEntity<ResponseDto> createAccount(CustomerDto customerDto) {
        accountsService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
    }

    @Override
    public ResponseEntity<CustomerDto> fetchAccountDetails(String mobileNumber) {
        CustomerDto customerDto = accountsService.fetchAccountDetails(mobileNumber);
        return ResponseEntity.ok(customerDto);
    }

    @Override
    public ResponseEntity<ResponseDto> updateAccountDetails(CustomerDto customerDto) {
        boolean isUpdated = accountsService.updateAccountDetails(customerDto);

        if (isUpdated) {
            return ResponseEntity.ok(
                    new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200)
            );
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseDto(AccountsConstants.STATUS_500, AccountsConstants.MESSAGE_500));
    }

    @Override
    public ResponseEntity<ResponseDto> deleteAccount(String mobileNumber) {
        boolean isDeleted = accountsService.deleteAccount(mobileNumber);

        if (isDeleted) {
            return ResponseEntity.ok(
                    new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200)
            );
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseDto(AccountsConstants.STATUS_500, AccountsConstants.MESSAGE_500));
    }
}