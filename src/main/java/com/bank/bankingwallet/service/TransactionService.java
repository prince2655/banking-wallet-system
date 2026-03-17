package com.bank.bankingwallet.service;


import com.bank.bankingwallet.dto.TransferRequest;
import com.bank.bankingwallet.entity.Account;
import com.bank.bankingwallet.entity.Transaction;
import com.bank.bankingwallet.entity.User;
import com.bank.bankingwallet.repository.AccountRepositry;
import com.bank.bankingwallet.repository.TransactionRepositry;

import com.bank.bankingwallet.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepositry accountRepositry;
    private final TransactionRepositry transactionRepositry;
    private final UserRepository userRepository;

    @Transactional
    public Transaction transfer(TransferRequest request) {

        //sender aur receiver dhundho

        Account sender = accountRepositry.findByAccountnumber(request.getSenderAccountNumber())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = accountRepositry.findByAccountnumber(request.getReceiverAccountNumber())
                .orElseThrow(() -> new RuntimeException("Receiver Accont not foumd"));

        //check the balance

        if (sender.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("insufficient balance!.");
        }

        //amount transfer karo

        sender.setBalance(sender.getBalance().subtract(request.getAmount()));
        receiver.setBalance(receiver.getBalance().add(request.getAmount()));

        accountRepositry.save(sender);
        accountRepositry.save(receiver);
        //transaction record

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(sender);
        transaction.setRecieverAccount(receiver);
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());

        return transactionRepositry.save(transaction);

    }
    //transaction history
    public List<Transaction> getHistory(String accountNumber){
        Account account=accountRepositry.findByAccountnumber(accountNumber)
                .orElseThrow(()->new RuntimeException("acccount not found"));

        return transactionRepositry.findBySenderAccountId(account.getId());

    }
    public List<Transaction> getMyHistory(String email){
        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("user not found"));
        List<Account> accounts=accountRepositry.findByUserId(user.getId());
        if(accounts.isEmpty()){
            throw new RuntimeException("no account found");
        }
        return transactionRepositry.findBySenderAccountId(accounts.get(0).getId());
    }

}
