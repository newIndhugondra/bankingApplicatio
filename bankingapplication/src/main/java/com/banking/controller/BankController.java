package com.banking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.banking.entity.Customer;
import com.banking.service.BankService;
@Controller
public class BankController {
          
	private final BankService service;


	public BankController(BankService service) {
	this.service = service;
	}


	@GetMapping("/")
	public String loginPage() {
	return "login";
	}


	@PostMapping("/login")
	public String login(@RequestParam String username,
	@RequestParam String password,
	Model model) {
	Customer c = service.login(username, password);
	if (c != null) {
	model.addAttribute("customer", c);
	return "dashboard";
	}
	model.addAttribute("error", "Invalid credentials");
	return "login";
	}


	@PostMapping("/deposit")
	public String deposit(@RequestParam int accNo,
	@RequestParam double amount,
	Model model) {
	service.deposit(accNo, amount);
	model.addAttribute("customers", service.getAllCustomers());
	return "customers";
	}


	@PostMapping("/withdraw")
	public String withdraw(@RequestParam int accNo,
	@RequestParam double amount,
	Model model) {
	service.withdraw(accNo, amount);
	model.addAttribute("customers", service.getAllCustomers());
	return "customers";
	}


	@GetMapping("/customers")
	public String customers(Model model) {
	model.addAttribute("customers", service.getAllCustomers());
	return "customers";
	}


}
