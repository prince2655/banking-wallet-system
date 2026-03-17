package com.bank.bankingwallet.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferRequest {

    @NotBlank(message = "sender account required")
    private String senderAccountNumber;

    @NotBlank(message = "reciever account required")
    private String receiverAccountNumber;

    @Positive(message = "Amount must be greater than 0")
    private BigDecimal amount;

    private String description;
}
