package com.kubebank.accounts.dto;

import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Data
public class CustomerDto {

    private String name;

    private String email;

    private String mobileNumber;

    private AccountsDto accountsDto;
}
