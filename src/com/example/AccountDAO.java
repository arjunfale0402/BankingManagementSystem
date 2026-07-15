package com.example;

import java.util.List;

public interface AccountDAO {

    void createAccount(Account account);

    void deposit(long accountNo, double amount);

    void withdraw(long accountNo, double amount);

    Account getAccount(long accountNo);

    List<Account> getAllAccounts();

    void deleteAccount(long accountNo);
}