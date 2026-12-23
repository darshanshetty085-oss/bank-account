package com.mcnz.maven;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup() {
        System.out.println("test case started----");
        account = new BankAccount(5000);
    }

    @Test
    void testWithdraw() {
        account.withdrawAmount(1000);
        assertEquals(4000, account.checkBalance());
    }

    @AfterEach
    void tearDown() {
        System.out.println("test case completed---");
    }
}