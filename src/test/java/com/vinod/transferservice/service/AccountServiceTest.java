package com.vinod.transferservice.service;

import com.vinod.transferservice.dto.AccountResponse;
import com.vinod.transferservice.dto.CreateAccountRequest;
import com.vinod.transferservice.entity.Account;
import com.vinod.transferservice.exception.AccountNotFoundException;
import com.vinod.transferservice.exception.DuplicateAccountException;
import com.vinod.transferservice.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    AccountRepository accountRepository;

    @InjectMocks
    AccountService accountService;

    @Test
    void get_returnsAccount_whenItExists() {
        // given: make findByAccountNumber("ACC1") return an Account (holder "Vinod", balance 5000.00)
        // when:  call accountService.get("ACC1")
        // then:  holderName is "Vinod"; balance equals 5000.00 (use compareTo, not equals)
        // given: a fake repository that returns an account
        Account account = new Account();
        account.setHolderName("Vinod");
        account.setBalance(new BigDecimal(5000.00));
        account.setAccountNumber("ACC1");

        when(accountRepository.findByAccountNumber("ACC1")).thenReturn(Optional.of(account));

        AccountResponse accountResponse = accountService.get("ACC1");

        assertEquals("Vinod", accountResponse.holderName());
        assertEquals(0,accountResponse.balance().compareTo(new BigDecimal("5000.00")));
        verify(accountRepository).findByAccountNumber("ACC1");
    }

    @Test
    void get_throws_whenAccountIsMissing() {
        // given: findByAccountNumber("NOPE") returns Optional.empty()
        // then:  calling get("NOPE") throws AccountNotFoundException (use assertThrows)
        when(accountRepository.findByAccountNumber("NOPE")).thenReturn(Optional.empty());
        assertThrows(AccountNotFoundException.class,()->accountService.get("NOPE"));
    }

    @Test
    void create_savesAndReturnsAccount() {
        // given: existsByAccountNumber("ACC2") is false; save(...) returns the same Account it receives
        // when:  create(new CreateAccountRequest("ACC2", "Anita", new BigDecimal("100.00")))
        // then:  the response has accountNumber "ACC2"; verify that save was called once
        when(accountRepository.existsByAccountNumber("ACC2")).thenReturn(false);
        when(accountRepository.save(any(Account.class))).thenAnswer(inv -> inv.getArgument(0));

        AccountResponse response = accountService.create(
                new CreateAccountRequest("ACC2", "Anita", new BigDecimal("100.00")));

        assertEquals("ACC2", response.accountNumber());
        assertEquals("Anita", response.holderName());
        assertEquals(0, response.balance().compareTo(new BigDecimal("100.00")));
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void create_throws_whenAccountNumberExists() {
        // given: existsByAccountNumber("ACC3") is true
        // then:  create(...) throws DuplicateAccountException, and save is NEVER called
        when(accountRepository.existsByAccountNumber("ACC3")).thenReturn(true);

        assertThrows(DuplicateAccountException.class,()->accountService.create(
                new CreateAccountRequest("ACC3", "Anita", new BigDecimal("100.00"))));

        verify(accountRepository, never()).save(any(Account.class));
    }
}