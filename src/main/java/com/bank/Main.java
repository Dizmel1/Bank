package com.bank;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        OperationsConsoleListener operations = context.getBean(OperationsConsoleListener.class);
        operations.start();
        context.close();
    }
}