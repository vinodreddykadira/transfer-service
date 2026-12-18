package com.vinod.transferservice;

import com.vinod.transferservice.entity.Account;
import com.vinod.transferservice.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DemoRunner implements CommandLineRunner {

    private final AccountRepository accountRepository;

    public DemoRunner(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public void run(String... args) {
        if (accountRepository.findByAccountNumber("ACC1001").isEmpty()) {
            Account a = new Account();
            a.setAccountNumber("ACC1001");
            a.setHolderName("Vinod");
            a.setBalance(new BigDecimal("5000.00"));
            accountRepository.save(a);
        }
        accountRepository.findByAccountNumber("ACC1001")
                .ifPresent(a -> System.out.println(a.getHolderName() + " " + a.getBalance()));
    }
}