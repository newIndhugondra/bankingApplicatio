package com.banking.DAO;
import java.util.*;
import org.springframework.stereotype.Repository;
import com.banking.entity.Customer;

@Repository
public class BankRepository{
	private List<Customer> customers = new ArrayList<>();
    public BankRepository() {
        Customer c = new Customer();
        c.setAccountNo(101);
        c.setName("Indhu");
        c.setUsername("indhu");
        c.setPassword("1234");
        c.setBalance(5000);
        customers.add(c);
    }

    public Customer findByUsernameAndPassword(String user, String pass) {
        return customers.stream()
                .filter(c -> c.getUsername().equals(user) && c.getPassword().equals(pass))
                .findFirst()
                .orElse(null);
    }

    public List<Customer> findAll() {
        return customers;
    }
}
