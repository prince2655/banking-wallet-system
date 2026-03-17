package com.bank.bankingwallet.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,unique = true)
    private String accountnumber;

    @Column(nullable = false)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    private LocalDateTime createdAt;

    @PrePersist
    public void prepersist(){
        this.createdAt=LocalDateTime.now();
        if(this.balance==null){
            this.balance=BigDecimal.ZERO;
        }
    }

    public enum AccountType{
        SAVING,CURRENT
    }


}
