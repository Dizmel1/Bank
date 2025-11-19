package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final AccountService accountService;
    private final Map<Integer, User> userMap = new HashMap<>();
    private final List<String> logins = new ArrayList<>();
    private int nextUserId = 1;
    @Value("${account.transfer-commission}")
    private int commission;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
    }

    public void createUser(String login) {
        List<Account> accountList = new ArrayList<>();
        int id = nextUserId;
        nextUserId++;
        boolean hasLogin = logins.contains(login);
        if (!hasLogin) {
            accountList.add(accountService.createFirstAccount(id));
            User user = new User(id, login, accountList);
            userMap.put(id, user);
            logins.add(login);
        }
        else System.out.println("Login already exists");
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

    public void withdraw(int id, int withdraw) {
        int index;
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            User user = entry.getValue();
            for (int i = 0; i < user.accountList().size(); i++) {
                if (user.accountList().get(i).id() == id) {
                    index = i;
                    user.accountList().set(index, accountService.withdrawAccount(id, withdraw));
                }
            }
        }
    }

    public void accountClose(int id) {
        int index;
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            User user = entry.getValue();
            if (user.accountList().size() > 1) {
                for (int i = 0; i < user.accountList().size(); i++) {
                    if (user.accountList().get(i).id() == id) {
                        if (user.accountList().get(i).userId() == user.id()) {
                            Account account = user.accountList().getFirst();
                            user.accountList().set(0, new Account(account.id(), account.userId(), account.moneyAmount() + accountService.closeAccount(id)));
                            index = i;
                            user.accountList().remove(index);
                        }
                    }
                }
                System.out.println("Account with ID " + id + " closed.");
            }
            else System.out.println("The user has only one account, you cannot close it.");
        }
    }

    public void accountTransfer(int id, int targetId, int amount) {
        int index;
        List<Account> accountList = new ArrayList<>();
        for (Map.Entry<Integer, User> entry : userMap.entrySet()) {
            User user = entry.getValue();
            for (int i = 0; i < user.accountList().size(); i++) {
                if (user.accountList().get(i).moneyAmount() >= amount) {
                    if (user.accountList().get(i).id() == id) {
                        index = i;
                        user.accountList().set(index, accountService.transferTo(id, amount));
                        accountList.add(user.accountList().get(i));
                    }
                    if(user.accountList().get(i).id() == targetId){
                        index = i;
                        accountList.add(user.accountList().get(i));
                        if (accountList.get(0).userId() == accountList.get(1).userId()){
                            user.accountList().set(index, accountService.transferFrom(targetId, amount));
                        }
                        if (accountList.get(0).userId() != accountList.get(1).userId()){
                            user.accountList().set(index, accountService.transferFrom(targetId, amount - commission));
                        }
                    }
                    System.out.println("Amount " + amount + " transferred from account with ID " + id + " to account with ID " + targetId);
                }
                else System.out.println("The user has: " + user.accountList().get(i).moneyAmount() + " you cannot transfer.");
            }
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