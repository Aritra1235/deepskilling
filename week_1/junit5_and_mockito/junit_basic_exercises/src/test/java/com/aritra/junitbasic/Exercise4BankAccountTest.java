package com.aritra.junitbasic;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Exercise4BankAccountTest {
    private BankAccount bankAccount;

    @BeforeEach
    void setUp() {
        bankAccount = new BankAccount(1000.0);
    }

    @AfterEach
    void tearDown() {
        bankAccount = null;
    }

    @Test
    void shouldDepositMoneyUsingArrangeActAssertPattern() {
        double depositAmount = 250.0;

        bankAccount.deposit(depositAmount);

        assertEquals(1250.0, bankAccount.getBalance());
    }

    @Test
    void shouldWithdrawMoneyUsingArrangeActAssertPattern() {
        double withdrawalAmount = 400.0;

        bankAccount.withdraw(withdrawalAmount);

        assertEquals(600.0, bankAccount.getBalance());
    }

    @Test
    void shouldThrowExceptionWhenWithdrawalExceedsBalance() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bankAccount.withdraw(1200.0)
        );

        assertEquals("Insufficient balance.", exception.getMessage());
    }
}
