import java.util.Scanner;

class User {
    
    int balance;

    User( int balance) {
        
        this.balance = balance;
    }
}

class Atm extends User {
    Scanner sc = new Scanner(System.in);

    Atm(int accountNumber, int balance) {
        super( balance);
    }

    public void withdrawal(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void checkBalance() {
        System.out.println("Available balance: " + balance);
    }

    public void menu() {
        while (true) {
            System.out.println("\nEnter: 1 for Withdrawal | 2 for Deposit | 3 for Check Balance | 4 to Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to withdraw: ");
                    int w = sc.nextInt();
                    withdrawal(w);
                }
                case 2 -> {
                    System.out.print("Enter amount to deposit: ");
                    int d = sc.nextInt();
                    deposit(d);
                }
                case 3 -> checkBalance();
                case 4 -> {
                    System.out.println("Thank you for using ATM.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        System.out.println("Welcome to the ATM Machine");

        Atm atm = new Atm(12345, 5000);
        atm.menu();
    }
}
