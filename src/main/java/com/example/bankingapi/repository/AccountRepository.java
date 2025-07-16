package com.example.bankingapi.repository;

import com.example.bankingapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer> {
    Optional<Account> findAccountsByAccountNumberIgnoreCase(String accountNumber);
    Optional<List<Account>> findAccountsByCustomer_Id(Integer customerId);
    void deleteAccountByAccountNumber(String accountNumber);

}
