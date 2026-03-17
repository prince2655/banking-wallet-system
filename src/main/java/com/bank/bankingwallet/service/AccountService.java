package com.bank.bankingwallet.service;


import com.bank.bankingwallet.entity.Account;
import com.bank.bankingwallet.entity.User;
import com.bank.bankingwallet.repository.AccountRepositry;
import com.bank.bankingwallet.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepositry accountRepositry;
    private final UserRepository userRepository;

    //account banao

    public Account createAccount(String email){
        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));

        //random account number generate
        String accountNumber="ACC"+(10000+new Random().nextInt(900000));

        Account account=new Account();
        account.setAccountnumber(accountNumber);
        account.setBalance(BigDecimal.ZERO);
        account.setAccountType(Account.AccountType.SAVING);
        account.setUser(user);

        return accountRepositry.save(account);
    }

    // check the balance

    public Account getAccount(String accountNumber){
        return accountRepositry.findByAccountnumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account not found"));
    }

    //user ke sare account dekhe
    public List<Account> getUserAccounts(String email){
        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));
        return accountRepositry.findByUserId(user.getId());
    }

    public Account deposit(String email,java.math.BigDecimal amount){
        //email se user dhundho
        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));
        //user ka pehla account lo
        List<Account> accounts=accountRepositry.findByUserId(user.getId());

        if(accounts.isEmpty()){
            throw new RuntimeException("No account found");
        }
        Account account=accounts.get(0);
        account.setBalance(account.getBalance().add(amount));
        return accountRepositry.save(account);
    }

    public Account withdraw(String email,java.math.BigDecimal amount){
        //eamil se user

        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));

        //user ka pehla accounnt lo
        List<Account> accounts=accountRepositry.findByUserId(user.getId());

        if(accounts.isEmpty()){
            throw new RuntimeException("no account found");
        }
        Account account=accounts.get(0);

        //balance check karo
        if(account.getBalance().compareTo(amount)<0){
            throw new RuntimeException("ineficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return accountRepositry.save(account);
    }
}
