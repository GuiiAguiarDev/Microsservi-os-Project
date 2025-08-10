package com.bank.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.bank.dto.CurrentAccountCreateRequest;
import com.bank.exception.ResourceNotFoundException;
import com.bank.model.CurrentAccount;
import com.bank.repository.CurrentAccountRepository;

@Service
public class CurrentAccountService {

	private final CurrentAccountRepository accountRepository;

	public CurrentAccountService(CurrentAccountRepository accountRepository) {
		this.accountRepository = accountRepository;

	}
	
	public CurrentAccount createCurrentAccount(CurrentAccountCreateRequest request) {
		CurrentAccount account = new CurrentAccount();
		account.setNumber(request.getNumber());
		account.setBalance(BigDecimal.ZERO);
		account.setCreateDate(LocalDate.now());
		return accountRepository.save(account);
	}
	

	public CurrentAccount deposit(Long accountId, BigDecimal amount) {
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new com.bank.exception.InvalidTransactionException("Valor do deposito deve ser maior que zero");

		}
		CurrentAccount account = accountRepository.findById(accountId)
				.orElseThrow(() -> new ResourceNotFoundException("conta not found"));

		account.setBalance(account.getBalance().add(amount));
		return accountRepository.save(account);
	}

	public BigDecimal getBalance(Long accountId) {
		CurrentAccount account = accountRepository.findById(accountId).orElseThrow(() -> new ResourceNotFoundException("account not found"));
		
	return account.getBalance();}

}
