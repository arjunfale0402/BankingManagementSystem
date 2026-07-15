package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    Connection con = DBConnection.getConnection();

    @Override
    public void createAccount(Account account) {

        try {

            String sql =
                    "INSERT INTO account VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setLong(1, account.getAccountNo());
            ps.setString(2, account.getName());
            ps.setDouble(3, account.getBalance());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Account Created Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deposit(long accountNo, double amount) {

        Account acc = getAccount(accountNo);

        if(acc == null) {
            System.out.println("Account Not Found");
            return;
        }

        double newBalance = acc.getBalance() + amount;

        try {

            String sql =
                    "UPDATE account SET balance=? WHERE account_no=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setDouble(1, newBalance);
            ps.setLong(2, accountNo);

            ps.executeUpdate();

            System.out.println("Amount Deposited Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void withdraw(long accountNo, double amount) {

        Account acc = getAccount(accountNo);

        if(acc == null) {
            System.out.println("Account Not Found");
            return;
        }

        if(acc.getBalance() < amount) {
            System.out.println("Insufficient Balance");
            return;
        }

        double newBalance = acc.getBalance() - amount;

        try {

            String sql =
                    "UPDATE account SET balance=? WHERE account_no=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setDouble(1, newBalance);
            ps.setLong(2, accountNo);

            ps.executeUpdate();

            System.out.println("Withdrawal Successful");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Account getAccount(long accountNo) {

        try {

            String sql =
                    "SELECT * FROM account WHERE account_no=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setLong(1, accountNo);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return new Account(
                        rs.getLong("account_no"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Account> getAllAccounts() {

        List<Account> accounts = new ArrayList<>();

        try {

            String sql = "SELECT * FROM account";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Account acc = new Account(
                        rs.getLong("account_no"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                );

                accounts.add(acc);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return accounts;
    }

    @Override
    public void deleteAccount(long accountNo) {

        try {

            String sql =
                    "DELETE FROM account WHERE account_no=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setLong(1, accountNo);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Account Deleted Successfully");
            else
                System.out.println("Account Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}