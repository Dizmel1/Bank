package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final AccountService accountService;
    private final Map<Integer, User> userMap;
    private int nextUserId = 1;

    public UserService(
            AccountService accountService,
            Map<Integer, User> userMap
    ) {
        this.accountService = accountService;
        this.userMap = userMap;
    }

    public void createUser(String login) {
        List<Account> accountList = new ArrayList<>();
        int id = nextUserId;
        nextUserId++;
        accountList.add(accountService.createAccount());
        User user = new User(id, login, accountList);
        userMap.put(id, user);
    }

    public User findUserById(int id) {
        return userMap.get(id);
    }

    public void getAllUsers() {
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

    public int getNextUserId() {
        return nextUserId;
    }

    public void setNextUserId(int nextUserId) {
        this.nextUserId = nextUserId;
    }

    public AccountService getAccountService() {
        return accountService;
    }


}
