package com.example;

import java.util.List;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountDAO dao = new AccountDAOImpl();

        while(true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. View All Accounts");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Account Number: ");
                    long accNo = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    dao.createAccount(
                            new Account(accNo,name,balance));
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLong();

                    System.out.print("Deposit Amount: ");
                    double amount = sc.nextDouble();

                    dao.deposit(accNo, amount);
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLong();

                    System.out.print("Withdraw Amount: ");
                    amount = sc.nextDouble();

                    dao.withdraw(accNo, amount);
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLong();

                    Account account =
                            dao.getAccount(accNo);

                    if(account != null)
                        System.out.println(account);
                    else
                        System.out.println("Account Not Found");

                    break;

                case 5:
                    List<Account> accounts =
                            dao.getAllAccounts();

                    if(accounts == null || accounts.isEmpty())
                        System.out.println("No Accounts Found");
                    else
                        accounts.forEach(System.out::println);

                    break;

                case 6:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLong();

                    dao.deleteAccount(accNo);
                    break;

                case 7:
                    sc.close();
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}