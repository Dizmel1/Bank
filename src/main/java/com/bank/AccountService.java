package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Value("${account.default-amount}")
    private int startMoneyAmount;
    private int nextAccountId = 0;


    public Account createFirstAccount(int userId) {
        nextAccountId++;
        return new Account(nextAccountId, userId, startMoneyAmount);
    }

    public Account createAccount(int userId) {
        nextAccountId++;
        int moneyAmount = 0;
        return new Account(nextAccountId, userId, moneyAmount);
    }

    public int getNextAccountId() {
        return nextAccountId;
    }

    public void setNextAccountId(int nextAccountId) {
        this.nextAccountId = nextAccountId;
    }
}
