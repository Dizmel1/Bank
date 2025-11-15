package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private int startMoneyAmount = 500;
    private int nextAccountId = 1;


    public Account createAccount() {
        int id = nextAccountId;
        nextAccountId++;
        return new Account(id, nextAccountId, startMoneyAmount);
    }

    public int getNextAccountId() {
        return nextAccountId;
    }

    public void setNextAccountId(int nextAccountId) {
        this.nextAccountId = nextAccountId;
    }
}
