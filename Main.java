
import java.util.Scanner;

class ATM {

    int balance = 5000;
    int pin = 1234;

    void checkBalance() {
        System.out.println("Available Balance: Rs." + balance);
    }

    void deposit(int amount) throws Exception {

        if (amount <= 0) {
            throw new Exception("Invalid deposit amount!");
        }

        balance += amount;

        System.out.println("Amount Deposited Successfully!");
        System.out.println("Current Balance: Rs." + balance);
    }

    void withdraw(int amount) throws Exception {

        if (amount <= 0) {
            throw new Exception("Invalid withdrawal amount!");
        }

        if (amount > balance) {
            throw new Exception("Insufficient Balance!");
        }

        balance -= amount;

        System.out.println("Please Collect Your Cash!");
        System.out.println("Remaining Balance: Rs." + balance);
    }

    void changePin(int oldPin, int newPin) throws Exception {

        if (oldPin != pin) {
            throw new Exception("Incorrect Old PIN!");
        }

        if (newPin < 1000 || newPin > 9999) {
            throw new Exception("PIN must contain 4 digits!");
        }

        pin = newPin;

        System.out.println("PIN Changed Successfully!");
    }
}

class Customer extends ATM {

    String name;

    Customer(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Welcome " + name);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer c = null;
        int choice;

        do {

            System.out.println("\n===== ATM SIMULATION =====");
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            try {

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        c = new Customer(name);

                        System.out.println("Account Created!");
                        c.display();
                        break;

                    case 2:
                        if (c == null)
                            throw new Exception("Create Account First!");

                        c.checkBalance();
                        break;

                    case 3:
                        if (c == null)
                            throw new Exception("Create Account First!");

                        System.out.print("Enter Amount: ");
                        int deposit = sc.nextInt();

                        c.deposit(deposit);
                        break;

                    case 4:
                        if (c == null)
                            throw new Exception("Create Account First!");

                        System.out.print("Enter Amount: ");
                        int withdraw = sc.nextInt();

                        c.withdraw(withdraw);
                        break;

                    case 5:
                        if (c == null)
                            throw new Exception("Create Account First!");

                        System.out.print("Enter Old PIN: ");
                        int oldPin = sc.nextInt();

                        System.out.print("Enter New PIN: ");
                        int newPin = sc.nextInt();

                        c.changePin(oldPin, newPin);
                        break;

                    case 6:
                        System.out.println("Thank You! Visit Again.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");

                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            } finally {

                System.out.println("--------------------------");

            }

        } while (true);
    }
}
