package com.bank.bankingwallet.controller;


import com.bank.bankingwallet.dto.TransferRequest;
import com.bank.bankingwallet.entity.Transaction;
import com.bank.bankingwallet.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    //fund transfer
    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transfer(
            @Valid @RequestBody TransferRequest request){
        return ResponseEntity.ok(transactionService.transfer(request));
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<Transaction>> getHistory(
            @PathVariable String accountNumber){
        return ResponseEntity.ok(transactionService.getHistory(accountNumber));
    }
    @GetMapping("/my-history")
    public ResponseEntity<List<Transaction>> getMyHistory(Authentication authentication){
        String email= authentication.getName();
        return ResponseEntity.ok(transactionService.getHistory(email));
    }
}
