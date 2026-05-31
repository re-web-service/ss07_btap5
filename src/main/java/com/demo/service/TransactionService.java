package com.demo.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(
            String walletAddress,
            double amount
    ) {

        return "Giao dịch thành công";
    }
}