package service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

import model.BankAccount;
import repository.BankAccountRepository;

@Service
public class BankAccountService {

    private final BankAccountRepository repo;

    public BankAccountService(BankAccountRepository repo) {
        this.repo = repo;
    }

    public BankAccount createAccount(String name, Double balance) {
        if (balance < 0) {
            throw new RuntimeException("Initial balance cannot be negative");
        }

        BankAccount acc = new BankAccount();
        acc.setName(name);
        acc.setBalance(balance);
        acc.setStatus("ACTIVE");
        acc.setLastTransactionType("ACCOUNT_CREATED");
        acc.setLastTransactionAmount(balance);
        acc.setLastTransactionAt(LocalDateTime.now());

        return repo.save(acc);
    }

    public BankAccount deposit(Long id, Double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than zero");
        }

        BankAccount acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        acc.setLastTransactionType("DEPOSIT");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());

        return repo.save(acc);
    }

    public BankAccount withdraw(Long id, Double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Withdraw amount must be greater than zero");
        }

        BankAccount acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.setLastTransactionType("WITHDRAW");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());

        return repo.save(acc);
    }

    public Double checkBalance(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getBalance();
    }
}
