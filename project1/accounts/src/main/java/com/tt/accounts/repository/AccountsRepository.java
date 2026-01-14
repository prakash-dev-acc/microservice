package com.tt.accounts.repository;

import com.tt.accounts.entity.Accounts;
import com.tt.accounts.entity.Customer;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long>
{
    // SELECT by Customer ID (NO @Modifying)
    Optional<Accounts> findByCustomer_CustomerId(Long customerId);

    // DELETE by Customer ID
    @Transactional
    void deleteByCustomer_CustomerId(Long customerId);
}
