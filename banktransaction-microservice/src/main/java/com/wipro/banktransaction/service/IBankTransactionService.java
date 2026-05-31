package com.wipro.banktransaction.service;

import java.util.List;

import com.wipro.banktransaction.entity.BankTransaction;

public interface IBankTransactionService {
	
	public BankTransaction save(BankTransaction t);
	public List<BankTransaction> getAll();

}
