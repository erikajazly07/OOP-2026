package activity4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Load accounts from CSV
        ArrayList<BankAccount> accounts = new ArrayList<>();
        loadAccounts(accounts);

        // User login
        Scanner sc = new Scanner(System.in);
        System.out.println("WELCOME TO JAVA ATM");
        System.out.println("Enter account number to proceed:");
        String acctNo = sc.nextLine().trim();
        System.out.println("Enter PIN:");
        int pin = sc.nextInt();

        // Find matching account
        Optional<BankAccount> newSessionUser = accounts.stream()
                .filter(account -> account.getAcctNo().equals(acctNo))
                .findFirst();

        // Validate account and PIN
        if (newSessionUser.isPresent()) {
            if (newSessionUser.get().isValidPin(pin)) {
                System.out.println("Welcome " + newSessionUser.get().getFullName() + "...");
                beginTransaction(newSessionUser.get(), accounts);
            } else {
                System.out.println("Invalid credentials...");
            }
        } else {
            System.out.println("Account not found...");
        }
        sc.close();
    }

    public static void beginTransaction(BankAccount account, ArrayList<BankAccount> accounts) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: PHP " + String.format("%.2f", account.getBalance()));
                    break;
                case 2:
                    System.out.print("Enter deposit amount: PHP ");
                    float depositAmt = sc.nextFloat();
                    if (account.deposit(depositAmt)) {
                        System.out.println("Deposit successful! New Balance: PHP " + String.format("%.2f", account.getBalance()));
                    }
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: PHP ");
                    float withdrawAmt = sc.nextFloat();
                    account.withdraw(withdrawAmt);
                    if (account.getBalance() >= 0) {
                        System.out.println("Current Balance: PHP " + String.format("%.2f", account.getBalance()));
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using Java ATM! Saving data...");
                    saveAccounts(accounts);
                    System.out.println("Data saved successfully. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
                    break;
            }
        } while (choice != 0);
        sc.close();
    }

    public static void loadAccounts(ArrayList<BankAccount> accounts) {
        try (Scanner reader = new Scanner(new File("accounts.csv"))) {
            reader.nextLine(); 
            while (reader.hasNextLine()) {
                String[] cols = reader.nextLine().split(",");
                String acctNo = cols[0].trim(); 
                String fullName = cols[1].trim();
                float balance = Float.parseFloat(cols[2]);
                int pin = Integer.parseInt(cols[3]);

                BankAccount acc = new BankAccount(acctNo, pin, balance, fullName);
                accounts.add(acc);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: accounts.csv file not found.");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid data format in accounts.csv.");
            e.printStackTrace();
        }
    }

    public static void saveAccounts(ArrayList<BankAccount> accounts) {
        try (PrintWriter writer = new PrintWriter(new File("accounts.csv"))) {
            writer.println("Account No,Full Name,Balance,PIN");
            for (BankAccount acc : accounts) {
                writer.printf("%s,%s,%.2f,%d%n",
                        acc.getAcctNo(),
                        acc.getFullName(),
                        acc.getBalance(),
                        acc.getPin());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not save to accounts.csv.");
            e.printStackTrace();
        }
    }
}