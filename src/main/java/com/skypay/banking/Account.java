package com.skypay.banking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {

    private int balance = 0;

    private static class Entry {
        final String date;
        final int amount;
        final int balanceAfter;

        Entry(String date, int amount, int balanceAfter) {
            this.date = date;
            this.amount = amount;
            this.balanceAfter = balanceAfter;
        }
    }

    private final List<Entry> history = new ArrayList<>();

    public void deposit(int amount) {
        deposit(amount, "");
    }

    public void withdraw(int amount) {
        withdraw(amount, "");
    }

    public void deposit(int amount, String date) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        history.add(new Entry(date, amount, balance));
    }

    public void withdraw(int amount, String date) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new IllegalArgumentException("Insufficient funds");

        balance -= amount;
        history.add(new Entry(date, -amount, balance)); // negative amount
    }

    public void printStatement() {
        System.out.println("Date || Amount || Balance");

        List<Entry> reversed = new ArrayList<>(history);
        Collections.reverse(reversed);

        for (Entry e : reversed) {
            System.out.println(
                    e.date + " || " + e.amount + " || " + e.balanceAfter
            );
        }
    }


    public static void main(String[] args) {
        Account a = new Account();
        a.deposit(1000, "10/01/2012");
        a.deposit(2000, "13/01/2012");
        a.withdraw(500, "14/01/2012");

        a.printStatement();
    }
}
