package com.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;

public interface CurrentAccountRepository extends JpaRepository<CurrentAccount, Long> {


}
