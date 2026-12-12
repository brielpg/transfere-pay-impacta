package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;
import com.bank.repository.AccountRepository;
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
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new Account("1234", "56789-0", "12345678900", 1000.0);
        testAccount.setId(1L);
    }

    @Test
    void testCreateAccount() {
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);

        Account result = accountService.createAccount("1234", "56789-0", "12345678900", 1000.0);

        assertNotNull(result);
        assertEquals("1234", result.getAgency());
        assertEquals("56789-0", result.getAccountNumber());
        assertEquals("12345678900", result.getCpf());
        assertEquals(1000.0, result.getBalance());
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void testGetBalance_Success() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));

        Double balance = accountService.getBalance(1L);

        assertEquals(1000.0, balance);
        verify(accountRepository, times(1)).findById(1L);
    }

    @Test
    void testGetBalance_AccountNotFound() {
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class, () -> accountService.getBalance(999L));
        verify(accountRepository, times(1)).findById(999L);
    }

    @Test
    void testAccountExists() {
        when(accountRepository.existsById(1L)).thenReturn(true);

        boolean exists = accountService.accountExists(1L);

        assertTrue(exists);
        verify(accountRepository, times(1)).existsById(1L);
    }

    @Test
    void testFindById() {
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));

        Optional<Account> result = accountService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(testAccount, result.get());
    }
}