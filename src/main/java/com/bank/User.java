package com.bank;

import java.util.List;

public record User(
        int id,
        String login,
        List<Account> accountList
) {


    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                '}';
    }
}
