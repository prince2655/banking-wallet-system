package com.bank.bankingwallet.repository;

import com.bank.bankingwallet.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepositry extends JpaRepository<Transaction,Long> {

    List<Transaction> findBySenderAccountId(Long accountId);
    List<Transaction> findByRecieverAccountId(Long accountId);
}
