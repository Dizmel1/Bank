package com.bank;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final AccountService accountService;
    private final Map<Integer, User> userMap = new HashMap<>();
    private int nextUserId = 1;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
    }

    public void createUser(String login) {
        List<Account> accountList = new ArrayList<>();
        int id = nextUserId;
        nextUserId++;
        accountList.add(accountService.createFirstAccount(id));
        User user = new User(id, login, accountList);
        userMap.put(id, user);
    }

    public void newAccount(int id) {
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            int userId = entry.getKey();
            if (userId == id) {
                User user = entry.getValue();
                user.accountList().add(accountService.createAccount(id));
            }
        }
    }

    public User findUserById(int id) {
        return userMap.get(id);
    }

    public void getAllUsers() {
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
    public void deposit(int id, int deposit) {
        int index;
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            User user = entry.getValue();
            for (int i = 0; i < user.accountList().size(); i++) {
                if (user.accountList().get(i).id() == id) {
                    index = i;
                    user.accountList().set(index, accountService.depositAccount(id, deposit));
                }
            }
        }
    }
    public void exception() {
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            accountService.exception();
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
