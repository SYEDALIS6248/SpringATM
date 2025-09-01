package projectATM;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class ATM {
    private Scanner scanner = new Scanner(System.in);

    public void createAccount() {
        try (Connection conn = Dbconnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO accounts (name, pin, balance) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.print("Set a 4-digit PIN: ");
            int pin = scanner.nextInt();

            stmt.setString(1, name);
            stmt.setInt(2, pin);
            stmt.setDouble(3, 0.0);
            stmt.executeUpdate();

           
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int accNumber = rs.getInt(1);
                System.out.println(" Account created successfully! Your Account Number: " + accNumber);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    public void depositMoney() {
        try (Connection conn = Dbconnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE account_number = ? AND pin = ?")) {

            System.out.print("Enter Account Number: ");
            int accNumber = scanner.nextInt();
            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();
            System.out.print("Enter deposit amount: ");
            double amount = scanner.nextDouble();

            stmt.setDouble(1, amount);
            stmt.setInt(2, accNumber);
            stmt.setInt(3, pin);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println(" Money deposited successfully!");
            } else {
                System.out.println(" Invalid account number or PIN.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

       public void withdrawMoney() {
        try (Connection conn = Dbconnector.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement("SELECT balance FROM accounts WHERE account_number = ? AND pin = ?");
             PreparedStatement updateStmt = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND pin = ?")) {

            System.out.print("Enter Account Number: ");
            int accNumber = scanner.nextInt();
            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();
            System.out.print("Enter withdrawal amount: ");
            double amount = scanner.nextDouble();

            checkStmt.setInt(1, accNumber);
            checkStmt.setInt(2, pin);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    updateStmt.setDouble(1, amount);
                    updateStmt.setInt(2, accNumber);
                    updateStmt.setInt(3, pin);
                    updateStmt.executeUpdate();
                    System.out.println(" Withdrawal successful! Remaining Balance: " + (balance - amount));
                } else {
                    System.out.println(" Insufficient funds!");
                }
            } else {
                System.out.println(" Invalid account number or PIN.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

       public void checkBalance() {
        try (Connection conn = Dbconnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT balance FROM accounts WHERE account_number = ? AND pin = ?")) {

            System.out.print("Enter Account Number: ");
            int accNumber = scanner.nextInt();
            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();

            stmt.setInt(1, accNumber);
            stmt.setInt(2, pin);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println(" Your account balance: $" + rs.getDouble("balance"));
            } else {
                System.out.println(" Invalid account number or PIN.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
