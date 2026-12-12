package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;
import com.bank.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account createAccount(String agency, String accountNumber, String cpf, Double initialBalance) {
        Account account = new Account(agency, accountNumber, cpf, initialBalance);
        return accountRepository.save(account);
    }

    public Double getBalance(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Conta não encontrada: " + accountId));
        return account.getBalance();
    }

    public boolean accountExists(Long accountId) {
        return accountRepository.existsById(accountId);
    }

    public Optional<Account> findById(Long accountId) {
        return accountRepository.findById(accountId);
    }

    @Transactional
    public void updateBalance(Long accountId, Double newBalance) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Conta não encontrada: " + accountId));
        account.setBalance(newBalance);
        accountRepository.save(account);
    }
}