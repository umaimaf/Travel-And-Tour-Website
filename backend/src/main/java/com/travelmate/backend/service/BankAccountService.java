package com.travelmate.backend.service;

import com.travelmate.backend.entity.BankAccount;
import com.travelmate.backend.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankAccountService {

    private final BankAccountRepository repo;

    public BankAccountService(BankAccountRepository repo) {
        this.repo = repo;
    }

    public BankAccount getActiveAccount() {
        return repo.getActiveBankAccount();
    }

    public List<BankAccount> getAll() {
        return repo.findAll();
    }

    public BankAccount save(BankAccount account) {

        // deactivate all old accounts
        repo.findAll().forEach(a -> {
            a.setActive(false);
            repo.save(a);
        });

        account.setActive(true);
        return repo.save(account);
    }
}
