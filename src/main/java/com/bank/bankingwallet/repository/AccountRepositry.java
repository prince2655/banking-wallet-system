package com.bank.bankingwallet.repository;

import com.bank.bankingwallet.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepositry extends JpaRepository<Account,Long> {

    Optional<Account> findByAccountnumber(String AccountNumber);
    List<Account> findByUserId(Long userId);

}
