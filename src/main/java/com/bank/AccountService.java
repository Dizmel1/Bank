package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccountService {
    @Value("${account.default-amount}")
    private int startMoneyAmount;
    private int nextAccountId = 0;
    private final List<Account> accounts = new ArrayList<>();


    public Account createFirstAccount(int userId) {
        nextAccountId++;
        accounts.add(new Account(nextAccountId, userId, startMoneyAmount));
        return new Account(nextAccountId, userId, startMoneyAmount);
    }

    public Account createAccount(int userId) {
        nextAccountId++;
        int moneyAmount = 0;
        accounts.add(new Account(nextAccountId, userId, moneyAmount));
        return new Account(nextAccountId, userId, moneyAmount);
    }

    public Account depositAccount(int id, int deposit) {
        Account newAccount = null;
        for (Account account : accounts) {
            if (account.id() == id) {
                if (deposit > 0) {
                    newAccount = new Account(account.id(), account.userId(), account.moneyAmount() + deposit);
                    accounts.set(accounts.indexOf(account), newAccount);
                }
                else{
                    newAccount = new Account(account.id(), account.userId(), account.moneyAmount());
                    System.out.println("Deposit amount must be greater than zero");
                }
            }
        }
        return newAccount;
    }

    public Account withdrawAccount(int id, int withdraw) {
        Account newAccount = null;
        for (Account account : accounts) {
            if (account.moneyAmount() >= withdraw) {
                if (account.id() == id) {
                    newAccount = new Account(account.id(), account.userId(), account.moneyAmount() - withdraw);
                    accounts.set(accounts.indexOf(account), newAccount);
                }
            }
            else{
                newAccount = new Account(account.id(), account.userId(), account.moneyAmount());
                System.out.println("Withdraw amount must not be greater than amount on the account");
            }
        }
        return newAccount;
    }

    public int closeAccount(int id) {
        int remainder = 0;
        for (Account account : accounts) {
            if (account.id() == id) {
                remainder = account.moneyAmount();
            }
        }
        return remainder;
    }

    public Account transferTo(int id, int amount) {
        Account newAccount = null;
        for (Account account : accounts) {
            if (account.id() == id) {
                newAccount = new Account(account.id(), account.userId(), account.moneyAmount() - amount);
                accounts.set(accounts.indexOf(account), newAccount);
            }
        }
        return newAccount;
    }
    public Account transferFrom(int targetId, int amount) {
        Account newAccount = null;
        for (Account account : accounts) {
            if (account.id() == targetId) {
                newAccount = new Account(account.id(), account.userId(), account.moneyAmount() + amount);
                accounts.set(accounts.indexOf(account), newAccount);
            }
        }
        return newAccount;
    }

    public int getNextAccountId() {
        return nextAccountId;
    }

    public void setNextAccountId(int nextAccountId) {
        this.nextAccountId = nextAccountId;
    }
}
