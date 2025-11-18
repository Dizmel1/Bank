package com.bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Component
public class OperationsConsoleListener {
    private final UserService userService;
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    @Autowired
    public OperationsConsoleListener(UserService userService) throws IOException {
        this.userService = userService;
    }

    public void start() throws IOException {
        while (true) {
            System.out.println("""
                    Please enter one of operation type:\s
                    -ACCOUNT_CREATE\s
                    -SHOW_ALL_USERS\s
                    -ACCOUNT_CLOSE\s
                    -ACCOUNT_WITHDRAW\s
                    -ACCOUNT_DEPOSIT\s
                    -ACCOUNT_TRANSFER\s
                    -USER_CREATE\s
                    """);
            String answer = reader.readLine();
            if (answer.equals("exit")) {
                break;
            }
            else if (answer.equalsIgnoreCase("-USER_CREATE")) {
                System.out.println("Enter login for new user:");
                answer = reader.readLine();
                userService.createUser(answer);
            }
            else if (answer.equalsIgnoreCase("-SHOW_ALL_USERS")) {
                userService.getAllUsers();
            }
            else if (answer.equalsIgnoreCase("-ACCOUNT_CREATE")) {
                System.out.println("Enter the user id for witch to create an account:");
                answer = reader.readLine();
                userService.newAccount(Integer.parseInt(answer));
            }
            else if (answer.equalsIgnoreCase("-ACCOUNT_DEPOSIT")) {
                System.out.println("Enter account ID:");
                int id = Integer.parseInt(reader.readLine());
                System.out.println("Enter amount to deposit:");
                int deposit = Integer.parseInt(reader.readLine());
                userService.deposit(id, deposit);

            }
            else if (answer.equalsIgnoreCase("-ACCOUNT_WITHDRAW")) {
                System.out.println("Enter account ID:");
                int id = Integer.parseInt(reader.readLine());
                System.out.println("Enter amount to withdraw:");
                int withdraw = Integer.parseInt(reader.readLine());
                userService.withdraw(id, withdraw);
            }
            else if (answer.equalsIgnoreCase("-ACCOUNT_CLOSE")) {
                System.out.println("Enter account ID to close:");
                int id = Integer.parseInt(reader.readLine());
                System.out.println("Account with ID" + id + " closed.");
                userService.accountClose(id);
            } else if (answer.equalsIgnoreCase("-ACCOUNT_TRANSFER")) {
                System.out.println("Enter sourse account ID:");
                int id = Integer.parseInt(reader.readLine());
                System.out.println("Enter target account ID:");
                int targetId = Integer.parseInt(reader.readLine());
                System.out.println("Enter amount to transfer:");
                int amount = Integer.parseInt(reader.readLine());
                System.out.println("Amount " + amount + "transferred from account with ID" + id + " to account with ID" + targetId);
                userService.accountTransfer(id, targetId, amount);
            }
            else if (answer.equalsIgnoreCase("example")) {
                userService.example();
            }
        }
    }

    public UserService getUserService() {
        return userService;
    }
}
