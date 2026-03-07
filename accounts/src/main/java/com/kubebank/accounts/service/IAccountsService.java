package com.kubebank.accounts.service;

import com.kubebank.accounts.dto.CustomerDto;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
public interface IAccountsService {

    void createAccount(CustomerDto customerDto);

    CustomerDto fetchAccountDetails(String mobileNumber);

    boolean updateAccountDetails(CustomerDto customerDto);

    boolean deleteAccount(String mobileNumber);
}
