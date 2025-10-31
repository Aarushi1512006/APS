import java.util.Scanner;

class Account {
    String username;
    String password;
    double balance;
    boolean isActive;

    Account(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.balance = balance;
        this.isActive = true;
    }
}

public class OnlineBanking {
    static Scanner sc = new Scanner(System.in);
    static Account[] accounts = new Account[100]; 
    static int accountCount = 0;
    static Account loggedIn = null;

    public static void main(String[] args) {
        int choice;

        while (true) {
            if (loggedIn == null) {
                System.out.println("\n=== Welcome to Online Banking System ===");
                System.out.println("1. Signup (Create new account)");
                System.out.println("2. Signin (Login to your account)");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1 -> signup();
                    case 2 -> signin();
                    case 3 -> {
                        System.out.println("Thank you for using Online Banking. Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } else {
                showMenu();
            }
        }
    }

    static void signup() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();


        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].username.equals(username) && accounts[i].isActive) {
                System.out.println("Username already exists! Try another.");
                return;
            }
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter initial deposit: ₹");
        double deposit = sc.nextDouble();
        sc.nextLine();

        accounts[accountCount++] = new Account(username, password, deposit);
        System.out.println("Account created successfully!");
    }


    static void signin() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        for (int i = 0; i < accountCount; i++) {
            Account acc = accounts[i];
            if (acc.isActive && acc.username.equals(username) && acc.password.equals(password)) {
                loggedIn = acc;
                System.out.println("Login successful! Welcome, " + username + ".");
                return;
            }
        }
        System.out.println("Invalid username or password!");
    }


    static void showMenu() {
        int choice;
        System.out.println("\n--- Banking Menu ---");
        System.out.println("1. View Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Close Account");
        System.out.println("6. Sign out");
        System.out.print("Enter choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> System.out.println("Your balance: ₹" + loggedIn.balance);
            case 2 -> deposit();
            case 3 -> withdraw();
            case 4 -> transfer();
            case 5 -> closeAccount();
            case 6 -> signout();
            default -> System.out.println("Invalid choice!");
        }
    }


    static void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (amt > 0) {
            loggedIn.balance += amt;
            System.out.println("₹" + amt + " deposited successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    static void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (amt > 0 && amt <= loggedIn.balance) {
            loggedIn.balance -= amt;
            System.out.println("₹" + amt + " withdrawn successfully!");
        } else {
            System.out.println("Invalid or insufficient balance!");
        }
    }

    static void transfer() {
        System.out.print("Enter receiver's username: ");
        String receiverName = sc.nextLine();
        System.out.print("Enter amount to transfer: ₹");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (amt <= 0 || amt > loggedIn.balance) {
            System.out.println("Invalid or insufficient balance!");
            return;
        }

        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].isActive && accounts[i].username.equals(receiverName)) {
                loggedIn.balance -= amt;
                accounts[i].balance += amt;
                System.out.println("₹" + amt + " transferred successfully to " + receiverName);
                return;
            }
        }

        System.out.println("Receiver not found!");
    }

    static void closeAccount() {
        System.out.print("Are you sure you want to close your account? (yes/no): ");
        String ans = sc.nextLine();
        if (ans.equalsIgnoreCase("yes")) {
            loggedIn.isActive = false;
            System.out.println("Account closed successfully!");
            loggedIn = null;
        }
    }

    static void signout() {
        System.out.println("Signed out successfully!");
        loggedIn = null;
    }
}