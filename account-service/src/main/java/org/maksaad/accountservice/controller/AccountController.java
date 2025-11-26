package org.maksaad.accountservice.controller;

import org.maksaad.accountservice.entity.Account;
import org.maksaad.accountservice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return accountRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account account) {
        return accountRepository.findById(id)
                .map(existingAccount -> {
                    existingAccount.setCustomerName(account.getCustomerName());
                    existingAccount.setBalance(account.getBalance());
                    existingAccount.setCurrency(account.getCurrency());
                    Account updatedAccount = accountRepository.save(existingAccount);
                    return ResponseEntity.ok(updatedAccount);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

