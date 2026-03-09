package bank;

import java.util.ArrayList;

public class BankSystem {

    private ArrayList<BankAccount> accounts;
    private int nextAccountNumber = 1001;

    public BankSystem() {

        accounts = FileUtil.loadAccounts();

        if(!accounts.isEmpty()) {

            nextAccountNumber =
                    accounts.get(accounts.size()-1).getAccountNumber()+1;

        }

    }

    public BankAccount createAccount(float balance,int pin) {

        BankAccount acc =
                new BankAccount(nextAccountNumber++,balance,pin);

        accounts.add(acc);

        FileUtil.saveAccounts(accounts);

        return acc;

    }

    public BankAccount login(int accNo,int pin) {

        for(BankAccount acc : accounts) {

            if(acc.getAccountNumber()==accNo && acc.getPin()==pin)
                return acc;

        }

        return null;

    }

    public BankAccount findAccount(int accNo) {

        for(BankAccount acc : accounts) {

            if(acc.getAccountNumber()==accNo)
                return acc;

        }

        return null;

    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }

}