package com.vinod.transferservice;

import com.vinod.transferservice.entity.Account;
import com.vinod.transferservice.entity.Transfer;
import com.vinod.transferservice.repository.AccountRepository;
import com.vinod.transferservice.repository.TransferRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DemoRunner implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public DemoRunner(AccountRepository accountRepository,
                      TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    @Override
    public void run(String... args) {
        seed();
        for (Transfer t : transferRepository.findAllWithAccounts()) {
            System.out.println(t.getFromAccount().getHolderName() + " -> "
                    + t.getToAccount().getHolderName() + " " + t.getAmount());
        }
    }

    private Account account(String number, String name) {
        return accountRepository.findByAccountNumber(number).orElseGet(() -> {
            Account a = new Account();
            a.setAccountNumber(number);
            a.setHolderName(name);
            a.setBalance(new BigDecimal("5000.00"));
            return accountRepository.save(a);
        });
    }

    private void transfer(Account from, Account to, String amount) {
        Transfer t = new Transfer();
        t.setFromAccount(from);
        t.setToAccount(to);
        t.setAmount(new BigDecimal(amount));
        t.setStatus("SUCCESS");
        t.setCreatedAt(LocalDateTime.now());
        transferRepository.save(t);
    }

    private void seed() {
        if (transferRepository.count() > 0) return;
        Account a = account("ACC1001", "Vinod");
        Account b = account("ACC1002", "Anita");
        Account c = account("ACC1003", "Ravi");
        transfer(a, b, "100.00");
        transfer(b, c, "200.00");
        transfer(c, a, "300.00");
    }
}