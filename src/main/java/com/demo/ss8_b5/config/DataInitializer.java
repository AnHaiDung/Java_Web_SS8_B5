package com.demo.ss8_b5.config;

import com.demo.ss8_b5.model.entity.AccountBalance;
import com.demo.ss8_b5.repository.AccountBalanceRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final AccountBalanceRepository accountBalanceRepository;

    @Override
    public void run(String... args) {
        createAccountIfNotExists("demo", 1_000_000.0);
        createAccountIfNotExists("poor", 1_000.0);
    }

    private void createAccountIfNotExists(String username, Double balance) {
        if (accountBalanceRepository.findByUsername(username).isEmpty()) {
            AccountBalance accountBalance = new AccountBalance();
            accountBalance.setUsername(username);
            accountBalance.setBalance(balance);
            accountBalanceRepository.save(accountBalance);
        }
    }
}
