package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;

    public TransferService(AccountRepository accountRepository, 
                           TransactionRepository transactionRepository,
                           AccountService accountService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.accountService = accountService;
    }

    @Transactional
    public Transaction transfer(Long fromAccountId, Long toAccountId, Double amount) {
        // Validar que as contas existem
        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new AccountNotFoundException("Conta de origem não encontrada: " + fromAccountId));
        
        Account toAccount = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new AccountNotFoundException("Conta de destino não encontrada: " + toAccountId));
        
        // Validar saldo suficiente
        if (fromAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Saldo insuficiente para transferência");
        }
        
        // Executar transferência
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
        
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
        
        // Registrar transação
        Transaction transaction = new Transaction(fromAccountId, toAccountId, amount);
        return transactionRepository.save(transaction);
    }
}