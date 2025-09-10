package com.example.utils;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void init() {
        account = new BankAccount(100.0); // fresh account before each test
    }

    @Test
    public void testDepositPositive() {
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance(), 0.0001);
    }

    @Test
    public void testDepositZeroOrNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10.0));
    }

    @Test
    public void testWithdrawLessThanBalance() {
        account.withdraw(30.0);
        assertEquals(70.0, account.getBalance(), 0.0001);
    }

    @Test
    public void testWithdrawMoreThanBalanceThrows() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(200.0));
    }

    @Test
    public void testWithdrawNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5.0));
    }
}
