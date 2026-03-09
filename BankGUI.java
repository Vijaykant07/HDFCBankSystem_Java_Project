package bank;

import javax.swing.*;
import java.awt.*;

public class BankGUI {

    private BankSystem bankSystem = new BankSystem();
    private BankAccount currentAccount = null;

    public BankGUI() {

        JFrame frame = new JFrame("HDFC BANK - Core Banking System");
        frame.setSize(450,650);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(15,1,10,10));
        panel.setBackground(new Color(230,240,255));

        JLabel title = new JLabel("HDFC BANK CORE SYSTEM",JLabel.CENTER);

        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setForeground(new Color(0,51,153));

        panel.add(title);

        JButton createBtn = new JButton("Create Account");
        JButton loginBtn = new JButton("Login");
        JButton showBtn = new JButton("Show All Accounts");
        JButton searchBtn = new JButton("Search Account");

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");

        JButton transferBtn = new JButton("Transfer Money");

        JButton balanceBtn = new JButton("Check Balance");

        JButton nomineeBtn = new JButton("Add Nominee");

        JButton detailsBtn = new JButton("Account Details");

        JButton transactionBtn = new JButton("Transactions");

        JButton logoutBtn = new JButton("Logout");

        JButton exitBtn = new JButton("Exit");

        JButton buttons[] = {

                createBtn,loginBtn,showBtn,searchBtn,
                depositBtn,withdrawBtn,transferBtn,
                balanceBtn,nomineeBtn,detailsBtn,
                transactionBtn,logoutBtn,exitBtn

        };

        for(JButton b : buttons) {

            b.setBackground(new Color(0,102,204));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial",Font.BOLD,14));

            panel.add(b);

        }

        frame.add(panel);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createBtn.addActionListener(e -> {

            int pin = Integer.parseInt(
                    JOptionPane.showInputDialog("Create PIN"));

            float balance = Float.parseFloat(
                    JOptionPane.showInputDialog("Initial Balance"));

            BankAccount acc =
                    bankSystem.createAccount(balance,pin);

            JOptionPane.showMessageDialog(null,
                    "Account Created\nAccount Number: "
                            + acc.getAccountNumber());

        });

        loginBtn.addActionListener(e -> {

            int accNo = Integer.parseInt(
                    JOptionPane.showInputDialog("Account Number"));

            int pin = Integer.parseInt(
                    JOptionPane.showInputDialog("PIN"));

            currentAccount = bankSystem.login(accNo,pin);

            if(currentAccount!=null)
                JOptionPane.showMessageDialog(null,"Login Success");
            else
                JOptionPane.showMessageDialog(null,"Invalid Login");

        });

        showBtn.addActionListener(e -> {

            String data="";

            for(BankAccount acc : bankSystem.getAccounts()) {

                data += "Account: "
                        + acc.getAccountNumber()+"\n";

            }

            JOptionPane.showMessageDialog(null,data);

        });

        searchBtn.addActionListener(e -> {

            int accNo=Integer.parseInt(
                    JOptionPane.showInputDialog("Account Number"));

            BankAccount acc = bankSystem.findAccount(accNo);

            if(acc!=null)
                JOptionPane.showMessageDialog(null,
                        "Account Found\nBalance: "
                                + acc.getBalance());
            else
                JOptionPane.showMessageDialog(null,"Account Not Found");

        });

        depositBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            float amt=Float.parseFloat(
                    JOptionPane.showInputDialog("Amount"));

            currentAccount.deposit(amt);

            FileUtil.saveAccounts(bankSystem.getAccounts());

        });

        withdrawBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            float amt=Float.parseFloat(
                    JOptionPane.showInputDialog("Amount"));

            currentAccount.withdraw(amt);

            FileUtil.saveAccounts(bankSystem.getAccounts());

        });

        transferBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            int accNo=Integer.parseInt(
                    JOptionPane.showInputDialog("Receiver Account"));

            float amt=Float.parseFloat(
                    JOptionPane.showInputDialog("Amount"));

            BankAccount receiver =
                    bankSystem.findAccount(accNo);

            if(receiver!=null){

                currentAccount.withdraw(amt);
                receiver.deposit(amt);

                FileUtil.saveAccounts(bankSystem.getAccounts());

                JOptionPane.showMessageDialog(null,"Transfer Successful");

            }

        });

        balanceBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            JOptionPane.showMessageDialog(null,
                    "Balance: "
                            + currentAccount.getBalance());

        });

        nomineeBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            String name =
                    JOptionPane.showInputDialog("Nominee Name");

            currentAccount.addNominee(name);

        });

        detailsBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            JOptionPane.showMessageDialog(null,
                    "Account Number: "
                            + currentAccount.getAccountNumber()
                            + "\nBalance: "
                            + currentAccount.getBalance()
                            + "\nNominee: "
                            + currentAccount.getNominee());

        });

        transactionBtn.addActionListener(e -> {

            if(currentAccount==null) return;

            String data="";

            for(Transaction t :
                    currentAccount.getTransactions()) {

                data += t.toString()+"\n";

            }

            JOptionPane.showMessageDialog(null,data);

        });

        logoutBtn.addActionListener(e -> {

            currentAccount=null;

            JOptionPane.showMessageDialog(null,"Logged Out");

        });

        exitBtn.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(
                    null,"Exit Application?");

            if(option==0)
                System.exit(0);

        });

    }

}