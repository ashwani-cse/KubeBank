package com.kubebank.accounts.repository;

import com.kubebank.accounts.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // derived named query to find customer by mobile number
    Optional<Customer> findByMobileNumber(String mobileNumber);

}
