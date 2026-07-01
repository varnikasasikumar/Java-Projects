package com.wipro.ftrs.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

import com.wipro.ftrs.entity.Account;
import com.wipro.ftrs.entity.TransactionRecord;
import com.wipro.ftrs.util.AccountNotFoundException;
import com.wipro.ftrs.util.InsufficientBalanceException;
import com.wipro.ftrs.util.InvalidTransactionException;

public class FinancialTransactionService {

    private ArrayList<Account> accounts;
    private ArrayList<TransactionRecord> transactions;
    public FinancialTransactionService(ArrayList<Account> accounts,
                                       ArrayList<TransactionRecord> transactions) {

        this.accounts = accounts;
        this.transactions = transactions;
    }

    
    public void addAccount(Account acc) {

        for (Account a : accounts) {
            if (a.getAccountId().equals(acc.getAccountId())) {
                System.out.println("Duplicate Account ID not allowed!");
                return;
            }
        }

        accounts.add(acc);
        System.out.println("Account Added Successfully.");
    }

    public Account findAccount(String accountId) throws AccountNotFoundException {

        for (Account acc : accounts) {
            if (acc.getAccountId().equals(accountId)) {
                return acc;
            }
        }

        throw new AccountNotFoundException(
                "Account not found with ID: " + accountId);
    }
    public void deposit(String accountId,double amount,String remarks) throws AccountNotFoundException,InvalidTransactionException {

        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive.");
        }

        if (remarks == null || remarks.isEmpty()) {
            throw new InvalidTransactionException("Remarks cannot be empty.");
        }

        Account acc = findAccount(accountId);

        acc.setBalance(acc.getBalance() + amount);

        TransactionRecord tr = new TransactionRecord(
                generateTransactionId(),
                accountId,
                "DEPOSIT",
                amount,
                LocalDate.now().toString(),
                remarks
        );

        transactions.add(tr);

        System.out.println("Deposit Successful.");
    }

    public void withdraw(String accountId,
                         double amount,
                         String remarks)

            throws AccountNotFoundException,
            InvalidTransactionException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive.");
        }

        if (remarks == null || remarks.isEmpty()) {
            throw new InvalidTransactionException("Remarks cannot be empty.");
        }

        Account acc = findAccount(accountId);

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient Balance.");
        }

        acc.setBalance(acc.getBalance() - amount);

        TransactionRecord tr = new TransactionRecord(
                generateTransactionId(),
                accountId,
                "WITHDRAW",
                amount,
                LocalDate.now().toString(),
                remarks
        );

        transactions.add(tr);

        System.out.println("Withdrawal Successful.");
    }

    public void transfer(String fromAccountId,
                         String toAccountId,
                         double amount,
                         String remarks)

            throws AccountNotFoundException,InvalidTransactionException,InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidTransactionException("Transfer amount must be positive.");
        }

        Account sender = findAccount(fromAccountId);
        Account receiver = findAccount(toAccountId);

        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance for transfer.");
        }
        sender.setBalance(sender.getBalance() - amount);

        receiver.setBalance(receiver.getBalance() + amount);

        TransactionRecord tr1 = new TransactionRecord(
                generateTransactionId(),
                fromAccountId,
                "TRANSFER-DEBIT",
                amount,
                LocalDate.now().toString(),
                remarks
        );
        TransactionRecord tr2 = new TransactionRecord(
                generateTransactionId(),
                toAccountId,
                "TRANSFER-CREDIT",
                amount,
                LocalDate.now().toString(),
                remarks
        );

        transactions.add(tr1);
        transactions.add(tr2);

        System.out.println("Transfer Successful.");
    }

    public ArrayList<TransactionRecord> getTransactionHistory(
            String accountId)

            throws AccountNotFoundException {

        findAccount(accountId);

        ArrayList<TransactionRecord> history =
                new ArrayList<>();

        for (TransactionRecord tr : transactions) {

            if (tr.getAccountId().equals(accountId)) {
                history.add(tr);
            }
        }

        return history;
    }

    
    public double calculateBalance(String accountId)
            throws AccountNotFoundException {

        Account acc = findAccount(accountId);

        return acc.getBalance();
    }

    public String generateAccountSummary(String accountId) {

        try {

            Account acc = findAccount(accountId);

            ArrayList<TransactionRecord> history =
                    getTransactionHistory(accountId);

            StringBuilder sb = new StringBuilder();

            sb.append("\n===== ACCOUNT SUMMARY =====\n");
            sb.append("Account ID       : ")
                    .append(acc.getAccountId()).append("\n");

            sb.append("Account Holder   : ")
                    .append(acc.getAccountHolderName()).append("\n");

            sb.append("Current Balance  : ")
                    .append(acc.getBalance()).append("\n");

            sb.append("Total Transactions : ")
                    .append(history.size()).append("\n");

            if (!history.isEmpty()) {

                TransactionRecord last =
                        history.get(history.size() - 1);

                sb.append("Last Transaction : ")
                        .append(last.getType())
                        .append(" Rs.")
                        .append(last.getAmount())
                        .append("\n");

                sb.append("Last Transaction Date : ")
                        .append(last.getDate())
                        .append("\n");
            }

            sb.append("===========================\n");

            return sb.toString();

        } catch (Exception e) {
            return e.getMessage();
        }
    }

    // Generate Unique Transaction ID
    private String generateTransactionId() {

        return "TXN-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }
}
