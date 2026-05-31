package com.wipro.banktransaction.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.banktransaction.entity.BankTransaction;
import com.wipro.banktransaction.repository.BankTransactionRepository;

@Service
public class BankTransactionService implements IBankTransactionService {

    @Autowired
    private BankTransactionRepository repo;
    @Override

    public BankTransaction save(BankTransaction t) {
        return repo.save(t);
    }
    @Override
    public List<BankTransaction> getAll() {
        return repo.findAll();
    }
}

