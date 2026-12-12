package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AccountService accountService;

    @InjectMocks
    private TransferService transferService;

    private Account fromAccount;
    private Account toAccount;

    @BeforeEach
    void setUp() {
        fromAccount = new Account("1234", "56789-0", "12345678900", 1000.0);
        fromAccount.setId(1L);
        
        toAccount = new Account("5678", "98765-0", "98765432100", 500.0);
        toAccount.setId(2L);
    }

    @Test
    void testTransferSuccess() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(toAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(fromAccount);
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> {
            Transaction t = invocation.getArgument(0);
            t.setId(1L);
            return t;
        });

        Transaction result = transferService.transfer(1L, 2L, 100.0);

        assertNotNull(result);
        assertEquals(1L, result.getFromAccountId());
        assertEquals(2L, result.getToAccountId());
        assertEquals(100.0, result.getAmount());
        
        // Verify balance was updated
        assertEquals(900.0, fromAccount.getBalance()); // 1000 - 100
        assertEquals(600.0, toAccount.getBalance()); // 500 + 100
        
        verify(accountRepository, times(2)).save(any(Account.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void testTransferInsufficientFunds() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(toAccount));

        assertThrows(InsufficientFundsException.class, 
            () -> transferService.transfer(1L, 2L, 2000.0));
        
        verify(accountRepository, never()).save(any(Account.class));
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    @Test
    void testTransferFromAccountNotFound() {
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());
        when(accountRepository.findById(2L)).thenReturn(Optional.of(toAccount));

        assertThrows(AccountNotFoundException.class, 
            () -> transferService.transfer(999L, 2L, 100.0));
    }

    @Test
    void testTransferToAccountNotFound() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class, 
            () -> transferService.transfer(1L, 999L, 100.0));
    }
}