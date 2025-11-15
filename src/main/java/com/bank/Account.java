package com.bank;

import org.springframework.beans.factory.annotation.Value;

public record Account(
        int id,
        int userId,
        int moneyAmount
) {

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", moneyAmount=" + moneyAmount +
                '}';
    }
}
