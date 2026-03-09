package bank;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    static String fileName = "accounts.txt";

    public static void saveAccounts(ArrayList<BankAccount> accounts) {

        try {

            PrintWriter pw = new PrintWriter(new FileWriter(fileName));

            for(BankAccount acc : accounts) {

                pw.println(
                        acc.getAccountNumber()+","+
                        acc.getPin()+","+
                        acc.getBalance()
                );

            }

            pw.close();

        }
        catch(Exception e) {

            e.printStackTrace();

        }

    }

    public static ArrayList<BankAccount> loadAccounts() {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                int accNo = Integer.parseInt(data[0]);
                int pin = Integer.parseInt(data[1]);
                float balance = Float.parseFloat(data[2]);

                accounts.add(new BankAccount(accNo,balance,pin));

            }

            br.close();

        }
        catch(Exception e) {}

        return accounts;

    }

}