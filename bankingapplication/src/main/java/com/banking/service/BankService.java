package com.banking.service;
import java.util.*;

import org.springframework.stereotype.Service;
import com.banking.entity.Customer;
import com.banking.DAO.BankRepository;
@Service
public class BankService {
	private final BankRepository repo;

    public BankService(BankRepository repo) {
        this.repo = repo;
    }

    public Customer login(String user, String pass) {
        return repo.findByUsernameAndPassword(user, pass);
    }

    public void deposit(int accNo, double amt) {
        repo.findAll().forEach(c -> {
            if (c.getAccountNo() == accNo) {
                c.setBalance(c.getBalance() + amt);
            }
        });
    }

    public void withdraw(int accNo, double amt) {
        repo.findAll().forEach(c -> {
            if (c.getAccountNo() == accNo && c.getBalance() >= amt) {
                c.setBalance(c.getBalance() - amt);
            }
        });
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }


}
