package learning;


import java.util.Scanner;

public class PRPBank {

    static final int MAX = 100;

    // Method to accept integer input
    static int readInt(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Method to accept non-empty text
    static String readText(Scanner sc, String message) {

        String value;

        do {
            System.out.print(message);
            value = sc.nextLine();

            if (value.trim().isEmpty()) {
                System.out.println("Input cannot be empty.");
            }

        } while (value.trim().isEmpty());

        return value;
    }

    // Method to accept a four-digit PIN
    static String readPin(Scanner sc, String message) {

        String pin;

        do {
            System.out.print(message);
            pin = sc.nextLine();

            if (!pin.matches("\\d{4}")) {
                System.out.println("PIN must contain exactly 4 digits.");
            }

        } while (!pin.matches("\\d{4}"));

        return pin;
    }

    // Method to create new customer
    static int createCustomer(
        String names[],
        int accountNumbers[],
        String passwords[],
        String pins[],
        double balances[],
        int count,
        Scanner sc
    ) {

        if (count >= MAX) {
            System.out.println("Bank customer limit reached.");
            return count;
        }

        System.out.print("Enter customer name: ");
        names[count] = sc.nextLine();

        accountNumbers[count] = 1001 + count;

        do {
            passwords[count] = readText(sc, "Create password (minimum 6 characters): ");

            if (passwords[count].length() < 6) {
                System.out.println("Password must contain at least 6 characters.");
            }

        } while (passwords[count].length() < 6);

        pins[count] = readPin(sc, "Create 4-digit PIN: ");

        balances[count] = 0;

        System.out.println("\nCustomer created successfully!");
        System.out.println("Account Number: " + accountNumbers[count]);
        System.out.println("Initial Balance: Rs. 0");

        return count + 1;
    }

    // Method to display all customers
    static void displayCustomers(
        String names[],
        int accountNumbers[],
        double balances[],
        int count
    ) {

        if (count == 0) {
            System.out.println("No customers found.");
            return;
        }

        System.out.println("\n----- ALL CUSTOMERS -----");

        for (int i = 0; i < count; i++) {

            System.out.println("Name: " + names[i]);
            System.out.println("Account Number: " + accountNumbers[i]);
            System.out.println("Balance: Rs. " + balances[i]);
            System.out.println("-------------------------");
        }
    }

    // Method to find customer account
    static int findCustomer(int accountNumbers[], int count, int accountNo) {

        for (int i = 0; i < count; i++) {

            if (accountNumbers[i] == accountNo) {
                return i;
            }
        }

        return -1;
    }

    // Method to authenticate using PIN
    static int authenticateByPin(
        int accountNumbers[],
        String pins[],
        int count,
        Scanner sc
    ) {

        int accountNo = readInt(sc, "Enter account number: ");

        int index = findCustomer(accountNumbers, count, accountNo);

        if (index == -1) {
            System.out.println("Account not found.");
            return -1;
        }

        String pin = readText(sc, "Enter PIN: ");

        if (pins[index].equals(pin)) {
            return index;
        }

        System.out.println("Incorrect PIN.");
        return -1;
    }

    // Method to show balance
    static void showBalance(
        int accountNumbers[],
        String pins[],
        double balances[],
        int count,
        Scanner sc
    ) {

        int index = authenticateByPin(accountNumbers, pins, count, sc);

        if (index != -1) {
            System.out.println("Available Balance: Rs. " + balances[index]);
        }
    }

    // Method to perform transactions
    static void transactions(
        int accountNumbers[],
        String pins[],
        double balances[],
        int count,
        Scanner sc
    ) {

        int index = authenticateByPin(accountNumbers, pins, count, sc);

        if (index == -1) {
            return;
        }

        System.out.println("\n1. Deposit Money");
        System.out.println("2. Withdraw Money");

        int choice = readInt(sc, "Enter your choice: ");

        if (choice == 1) {

            double amount = readAmount(sc);

            balances[index] = balances[index] + amount;

            System.out.println("Money deposited successfully!");
            System.out.println("New Balance: Rs. " + balances[index]);

        } else if (choice == 2) {

            double amount = readAmount(sc);

            if (amount <= balances[index]) {

                balances[index] = balances[index] - amount;

                System.out.println("Money withdrawn successfully!");
                System.out.println("New Balance: Rs. " + balances[index]);

            } else {
                System.out.println("Insufficient balance.");
            }

        } else {
            System.out.println("Invalid transaction choice.");
        }
    }

    // Method to accept a valid transaction amount
    static double readAmount(Scanner sc) {

        while (true) {
            try {
                System.out.print("Enter amount: Rs. ");
                double amount = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }

                System.out.println("Amount must be greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid amount.");
            }
        }
    }

    // Method to change password
    static void changePassword(
        int accountNumbers[],
        String passwords[],
        int count,
        Scanner sc
    ) {

        int accountNo = readInt(sc, "Enter account number: ");

        int index = findCustomer(accountNumbers, count, accountNo);

        if (index == -1) {
            System.out.println("Account not found.");
            return;
        }

        String oldPassword = readText(sc, "Enter old password: ");

        if (passwords[index].equals(oldPassword)) {

            String newPassword;

            do {
                newPassword = readText(sc, "Enter new password (minimum 6 characters): ");

                if (newPassword.length() < 6) {
                    System.out.println("Password must contain at least 6 characters.");
                }

            } while (newPassword.length() < 6);

            passwords[index] = newPassword;

            System.out.println("Password changed successfully!");

        } else {
            System.out.println("Incorrect old password.");
        }
    }

    // Method to change PIN
    static void changePin(
        int accountNumbers[],
        String pins[],
        int count,
        Scanner sc
    ) {

        int accountNo = readInt(sc, "Enter account number: ");

        int index = findCustomer(accountNumbers, count, accountNo);

        if (index == -1) {
            System.out.println("Account not found.");
            return;
        }

        String oldPin = readText(sc, "Enter old PIN: ");

        if (pins[index].equals(oldPin)) {

            pins[index] = readPin(sc, "Enter new 4-digit PIN: ");

            System.out.println("PIN changed successfully!");

        } else {
            System.out.println("Incorrect old PIN.");
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // Arrays to store customer information
        String names[] = new String[MAX];
        int accountNumbers[] = new int[MAX];
        String passwords[] = new String[MAX];
        String pins[] = new String[MAX];
        double balances[] = new double[MAX];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== PRP BANK =====");
            System.out.println("1. Create New Customer");
            System.out.println("2. Display All Customers");
            System.out.println("3. Show Balance");
            System.out.println("4. Transactions");
            System.out.println("5. Change Password");
            System.out.println("6. Change PIN");
            System.out.println("7. Exit");

            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {

                case 1:
                    count = createCustomer(
                        names, accountNumbers, passwords,
                        pins, balances, count, sc
                    );
                    break;

                case 2:
                    displayCustomers(
                        names, accountNumbers, balances, count
                    );
                    break;

                case 3:
                    showBalance(
                        accountNumbers, pins, balances, count, sc
                    );
                    break;

                case 4:
                    transactions(
                        accountNumbers, pins, balances, count, sc
                    );
                    break;

                case 5:
                    changePassword(
                        accountNumbers, passwords, count, sc
                    );
                    break;

                case 6:
                    changePin(
                        accountNumbers, pins, count, sc
                    );
                    break;

                case 7:
                    System.out.println("Thank you for using PRP Bank!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
