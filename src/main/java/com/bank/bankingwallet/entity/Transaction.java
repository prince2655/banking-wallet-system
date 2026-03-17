package com.bank.bankingwallet.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_account_id",nullable = false)
    private Account senderAccount;

    @ManyToOne
    @JoinColumn(name="reciever_account_id",nullable = false)
    private Account recieverAccount;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String description;

    private LocalDateTime time;

    @PrePersist
    public void prepersist(){
        this.time=LocalDateTime.now();
        this.status= TransactionStatus.SUCCESS;
    }
    public enum TransactionStatus{
        SUCCESS,FAILED,PENDING
    }

}
