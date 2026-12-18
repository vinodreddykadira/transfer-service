package com.vinod.transferservice.service;

import com.vinod.transferservice.dto.*;
import com.vinod.transferservice.entity.Account;
import com.vinod.transferservice.exception.AccountNotFoundException;
import com.vinod.transferservice.exception.DuplicateAccountException;
import com.vinod.transferservice.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.NoSuchElementException;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse create(CreateAccountRequest request) {
        if (accountRepository.existsByAccountNumber(request.accountNumber())) {
            throw new DuplicateAccountException(request.accountNumber());
        }
        Account account = new Account();
        account.setAccountNumber(request.accountNumber());
        account.setHolderName(request.holderName());
        account.setBalance(request.initialBalance());
        return toResponse(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public AccountResponse get(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
        return toResponse(account);
    }

    private AccountResponse toResponse(Account a) {
        return new AccountResponse(a.getId(), a.getAccountNumber(), a.getHolderName(), a.getBalance());
    }
}