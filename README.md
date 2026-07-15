# Banking Management System

## 📌 Project Overview
The Banking Management System is a console-based Java application developed using Java, JDBC, MySQL, and the DAO Design Pattern. The project allows users to perform basic banking operations and stores account information in a MySQL database.

## 🚀 Features
- Create New Account
- Deposit Money
- Withdraw Money
- View Account Details
- View All Accounts
- Delete Account
- MySQL Database Integration

## 🛠 Technologies Used
- Java
- JDBC
- MySQL
- DAO Design Pattern
- Eclipse IDE

## 📂 Project Structure

BankingManagementSystem
│
├── Account.java
├── AccountDAO.java
├── AccountDAOImpl.java
├── DBConnection.java
└── BankApp.java

## 🗄 Database Setup

Create a database named `bankdb` and execute the following SQL query:

```sql
CREATE DATABASE bankdb;

USE bankdb;

CREATE TABLE account(
    account_no BIGINT PRIMARY KEY,
    name VARCHAR(100),
    balance DOUBLE
);
