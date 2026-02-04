package com.example.junitmockitodemo.service;

import com.example.junitmockitodemo.entity.BankAccount;
import com.example.junitmockitodemo.repository.BankAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BankAccountService {
    private final BankAccountRepository bankAccountRepository;

    public void transferMoney(Long fromId,Long toId, Double amount){
        BankAccount from = bankAccountRepository.findById(fromId).orElseThrow(()-> new RuntimeException("Sender not found"));

        BankAccount to = bankAccountRepository.findById(toId).orElseThrow(()->new RuntimeException("Receiver not found"));

        if (from.getBalance()<amount){
            throw new IllegalArgumentException("Insufficient balance");
        }
        from.setBalance(from.getBalance()-amount);
        to.setBalance(to.getBalance()+amount);

        bankAccountRepository.save(from);
        bankAccountRepository.save(to);

    }

}
