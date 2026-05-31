package com.wipro.banktransaction.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.banktransaction.entity.BankTransaction;
import com.wipro.banktransaction.service.BankTransactionService;

@RestController
@RequestMapping("/transactions")
public class BankTransactionController {

    @Autowired
    private BankTransactionService service;

    @PostMapping
    public BankTransaction insert(@RequestBody BankTransaction t) {
        return service.save(t);
    }

    @GetMapping
    public List<BankTransaction> getAll() {
        return service.getAll();
    }
}