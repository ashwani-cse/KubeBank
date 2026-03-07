package com.kubebank.accounts.repository;

import com.kubebank.accounts.entity.Accounts;
import com.kubebank.accounts.entity.Customer;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long> {

    Optional<Accounts> findByCustomerId(Long customerId);

    /**
     * Custom query method to delete accounts by customer ID. This method is not provided by default in JpaRepository,
     * so we need to define it explicitly. The @Modifying annotation is used to indicate that this method will perform
     * a delete operation, and the @Transactional annotation ensures that the delete operation is executed within a transaction.
     *
     * For pre-defined delete methods like deleteById, deleteAll, etc., we don't need to use @Modifying or @Transactional,
     * as they are already handled by Spring Data JPA. However, for custom delete operations that are not part of the standard
     * repository methods, we must use these annotations to ensure proper execution and transaction management.
     */
    @Transactional
    @Modifying
    void deleteByCustomerId(Long customerId);
}
