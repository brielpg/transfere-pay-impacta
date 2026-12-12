package com.bank.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agency", nullable = false)
    private String agency;

    @Column(name = "account_number", nullable = false)
    private String accountNumber;

    @Column(name = "cpf", nullable = false)
    private String cpf;

    @Column(name = "balance", nullable = false)
    private Double balance;

    public Account() {
    }

    public Account(String agency, String accountNumber, String cpf, Double balance) {
        this.agency = agency;
        this.accountNumber = accountNumber;
        this.cpf = cpf;
        this.balance = balance;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}