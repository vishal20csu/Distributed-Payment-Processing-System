package com.transaction.lab.service;

import com.transaction.lab.entities.Transaction;
import com.transaction.lab.entities.User;
import com.transaction.lab.repository.TransactionRepository;
import com.transaction.lab.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransferService {
    private final UserRepository user;
    private final TransactionRepository transactionRepository;
    public TransferService(UserRepository user, TransactionRepository transactionRepository){
        this.user=user;
        this.transactionRepository=transactionRepository;
    }
    @Transactional
    public void transfer(Long fromUserId, Long toUserId, BigDecimal amount){
        User A= user.findById(fromUserId).orElseThrow(()->  new RuntimeException("Sender not found"));
        User B = user.findById(toUserId).orElseThrow(()-> new RuntimeException("Receiver not found"));

        if(A.getBalance().compareTo(amount)<0){
            throw new RuntimeException("Insufficient Balance");
        }

        A.setBalance(A.getBalance().subtract(amount));
        B.setBalance(B.getBalance().add(amount));

        // record transaction

        Transaction txn= new Transaction();



    }


}
