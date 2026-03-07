package com.kubebank.accounts.dto;

import jakarta.persistence.Column;
import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Data
public class AccountsDto {

    private Long accountNumber;

    private String accountType;

    private String branchAddress;

}
