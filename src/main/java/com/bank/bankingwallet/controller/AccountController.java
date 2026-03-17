package com.bank.bankingwallet.controller;


import com.bank.bankingwallet.entity.Account;
import com.bank.bankingwallet.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    //account banao

    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(Authentication authentication){
        String email=authentication.getName();
        return ResponseEntity.ok(accountService.createAccount(email));
    }

    //check the balance

    @GetMapping("/{accountNumber}")
    public  ResponseEntity<Account> getAccount(@PathVariable String accountNumber){
        return ResponseEntity.ok(accountService.getAccount(accountNumber));
    }

    //check user's all account

    @GetMapping("/my-accounts")
    public ResponseEntity<List<Account>> getUserAccounts(Authentication authentication){
        String email=authentication.getName();
        return ResponseEntity.ok(accountService.getUserAccounts(email));
    }

    @PostMapping("/deposit")
    public ResponseEntity<Account> deposit(
            Authentication authentication,@RequestParam java.math.BigDecimal amount){
        String email=authentication.getName();
        return ResponseEntity.ok(accountService.deposit(email,amount));
    }
    @PostMapping("/withdraw")
    public ResponseEntity<Account> withdraw(Authentication authentication,
                                            @RequestParam java.math.BigDecimal amount){
        String email=authentication.getName();
        return ResponseEntity.ok(accountService.withdraw(email,amount));

    }

}
