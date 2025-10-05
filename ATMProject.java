import java.util.Scanner;

// Abstract Class (Abstraction)
abstract class Account {
    private String accountNumber; // Encapsulation
    private double balance;
    private int pin; // PIN for authentication

    public Account(String accountNumber, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    // Getters and setters (Encapsulation)
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public int getPin() { return pin; }

    // Abstract method
    public abstract void withdraw(double amount);

    // Normal method
    public void deposit(double amount) {
        balance += amount;
        System.out.println(" Deposited: " + amount + " | New Balance: " + balance);
    }
}

// SavingsAccount class (Inheritance + Method Overriding)
class SavingsAccount extends Account {
    private double withdrawalLimit = 20000;

    public SavingsAccount(String accNo, double balance, int pin) {
        super(accNo, balance, pin);
    }

    // Overriding
    @Override
    public void withdraw(double amount) {
        if (amount > withdrawalLimit) {
            System.out.println(" Withdrawal limit exceeded!");
        } else if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println(" Withdrawn: " + amount + " | Remaining Balance: " + getBalance());
        } else {
            System.out.println(" Insufficient Balance!");
        }
    }
}

// CurrentAccount class (Inheritance + Overriding)
class CurrentAccount extends Account {
    public CurrentAccount(String accNo, double balance, int pin) {
        super(accNo, balance, pin);
    }

    // Overriding
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println(" Withdrawn: " + amount + " | Remaining Balance: " + getBalance());
        } else {
            System.out.println(" Overdraft not allowed!");
        }
    }
}

// ATM Class (Overloading + Polymorphism)
class ATM {
    // Overloaded methods (Compile-time Polymorphism)
    public void checkBalance(Account acc) {
        System.out.println("Account " + acc.getAccountNumber() + " Balance: " + acc.getBalance());
    }

    public void checkBalance(Account acc, String message) {
        System.out.println(message + " | Account " + acc.getAccountNumber() + " Balance: " + acc.getBalance());
    }

    // Runtime polymorphism
    public void withdrawMoney(Account acc, double amount) {
        acc.withdraw(amount);
    }
}

// Main Class
public class ATMProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Choose account type
        System.out.println(" Welcome to Java ATM Machine");
        System.out.println("Select Account Type: ");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int choice = sc.nextInt();

        Account account;
        if (choice == 1) {
            account = new SavingsAccount("S123", 50000, 1234); // PIN = 1234
        } else {
            account = new CurrentAccount("C456", 30000, 4321); // PIN = 4321
        }

        // PIN Authentication
        int attempts = 0;
        boolean authenticated = false;
        while (attempts < 3) {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = sc.nextInt();
            if (enteredPin == account.getPin()) {
                authenticated = true;
                System.out.println(" PIN Verified! Access Granted.");
                break;
            } else {
                attempts++;
                System.out.println(" Wrong PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (!authenticated) {
            System.out.println(" Card Blocked due to 3 wrong attempts!");
            sc.close();
            return;
        }

        ATM atm = new ATM();
        int option;

        // ATM Menu
        do {
            System.out.println("\n========= ATM MENU =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    atm.checkBalance(account);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    atm.withdrawMoney(account, withdraw);
                    break;
                case 4:
                    System.out.println(" Thank you for using ATM!");
                    break;
                default:
                    System.out.println(" Invalid option, try again!");
            }
        } while (option != 4);

        sc.close();
    }
}
