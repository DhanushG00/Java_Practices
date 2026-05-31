package com.wipro.banktransaction.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.wipro.banktransaction.entity.BankTransaction;
@Repository
public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByAmountGreaterThan(double amount);

    @Query("SELECT t FROM BankTransaction t WHERE t.amount < :amt")
    List<BankTransaction> findLessAmount(double amt);
}

