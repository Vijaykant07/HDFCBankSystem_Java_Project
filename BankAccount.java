package bank;

import java.util.ArrayList;

public class BankAccount {

    private int accountNumber;
    private float balance;
    private int pin;
    private String nominee;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public BankAccount(int accNo, float balance, int pin) {

        this.accountNumber = accNo;
        this.balance = balance;
        this.pin = pin;

    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getPin() {
        return pin;
    }

    public float getBalance() {
        return balance;
    }

    public void deposit(float amount) {

        balance += amount;
        transactions.add(new Transaction("Deposit", amount));

    }

    public void withdraw(float amount) {

        if(amount <= balance) {

            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));

        }

    }

    public void addNominee(String name) {
        nominee = name;
    }

    public String getNominee() {
        return nominee;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

}