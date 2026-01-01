package controller;
import org.springframework.web.bind.annotation.*;

import model.BankAccount;
import service.BankAccountService;

@RestController
@RequestMapping("/bank")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public BankAccount create(@RequestParam String name,
                              @RequestParam Double balance) {
        return service.createAccount(name, balance);
    }

    @PutMapping("/deposit/{id}")
    public BankAccount deposit(@PathVariable Long id,
                               @RequestParam Double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/withdraw/{id}")
    public BankAccount withdraw(@PathVariable Long id,
                                @RequestParam Double amount) {
        return service.withdraw(id, amount);
    }

    @GetMapping("/balance/{id}")
    public Double balance(@PathVariable Long id) {
        return service.checkBalance(id);
    }
}