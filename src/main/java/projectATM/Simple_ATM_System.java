package projectATM;
import java.util.Scanner;

public class Simple_ATM_System {
	    public static void main(String[] args) {
	        ATM atm = new ATM();
	        Scanner scanner = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n===== ATM SYSTEM =====");
	            System.out.println("1️ -> Create Account");
	            System.out.println("2️ -> Deposit Money");
	            System.out.println("3️ -> Withdraw Money");
	            System.out.println("4️ -> Check Balance");
	            System.out.println("5️ -> Exit");
	            System.out.print("Choose an option: ");

	            int choice = scanner.nextInt();
	            switch (choice) {
	                case 1:
	                    atm.createAccount();
	                    break;
	                case 2:
	                    atm.depositMoney();
	                    break;
	                case 3:
	                    atm.withdrawMoney();
	                    break;
	                case 4:
	                    atm.checkBalance();
	                    break;
	                case 5:
	                    System.out.println("Exiting... Thank you!");
	                    scanner.close();
	                    System.exit(0);
	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        }
	    }
	}
