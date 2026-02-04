package com.example.junitmockitodemo.service;

import com.example.junitmockitodemo.entity.BankAccount;
import com.example.junitmockitodemo.repository.BankAccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class BankAccountServiceTest {
    @Mock
    private BankAccountRepository repository;

    @InjectMocks
    private BankAccountService service;

    @Test
    void shouldTransferMoneySuccessfully(){
        BankAccount sender = new BankAccount();
        sender.setId(1L);
        sender.setOwnerName("vusal");
        sender.setBalance(1000.0);

        BankAccount receiver = new BankAccount();
        receiver.setId(2L);
        receiver.setOwnerName("Ali");
        receiver.setBalance(500.0);

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(sender));

        Mockito.when(repository.findById(2L)).thenReturn(Optional.of(receiver));

        service.transferMoney(sender.getId(),receiver.getId(),300.0);
        assertEquals(700.0, sender.getBalance());
        assertEquals(800.0,receiver.getBalance());
        Mockito.verify(repository,Mockito.times(2)).save(Mockito.any());
    }

    @Test
    void shouldThrowExceptionWhenBalanceIsNotEnough(){

        BankAccount sender = new BankAccount();
        sender.setId(1L);
        sender.setBalance(100.0);

        BankAccount receiver = new BankAccount();
        receiver.setId(2L);
        receiver.setBalance(500.0);

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(sender));
        Mockito.when(repository.findById(2L)).thenReturn(Optional.of(receiver));

        Exception exception = assertThrows(IllegalArgumentException.class,()->service.transferMoney(sender.getId(),receiver.getId(),300.0));

        assertEquals("Insufficient balance",exception.getMessage());
    }
}
