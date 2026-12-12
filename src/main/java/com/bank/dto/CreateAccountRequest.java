package com.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateAccountRequest {

    @NotBlank(message = "Agência é obrigatória")
    private String agency;

    @NotBlank(message = "Número da conta é obrigatório")
    private String accountNumber;

    @NotBlank(message = "CPF é obrigatório")
    private String cpf;

    @NotNull(message = "Saldo inicial é obrigatório")
    @Positive(message = "Saldo inicial deve ser positivo")
    private Double initialBalance;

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

    public Double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(Double initialBalance) {
        this.initialBalance = initialBalance;
    }
}