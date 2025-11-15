package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Value("${account.default-amount}")
    private int startMoneyAmount;
    private int nextAccountId = 1;


    public Account createFirstAccount(int userId) {
        int id = nextAccountId;
        return new Account(id, userId, startMoneyAmount);
    }

    public int getNextAccountId() {
        return nextAccountId;
    }

    public void setNextAccountId(int nextAccountId) {
        this.nextAccountId = nextAccountId;
    }
}
