import java.util.Scanner;

public class BankMenu {

    private BankSystem bank;
    private Scanner input;

    public BankMenu() {
        bank = new BankSystem();
        input = new Scanner(System.in);
    }

    public void pressAnyKey() {
        System.out.println("Press Enter to continue...");
        input.nextLine();
    }

    // ================= MAIN MENU =================

    public void displayMainMenu() {
        System.out.println("===== Bank Branch System =====");
        System.out.println("1. Admin");
        System.out.println("2. Customer");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public void start() {
        while (true) {
            displayMainMenu();

            if (!input.hasNextInt()) {
                System.out.println("Wrong choice");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    adminMenu();
                    break;

                case 2:
                    customerMenu();
                    break;

                case 3:
                    System.out.println("Goodbye");
                    return;

                default:
                    System.out.println("Wrong choice");
                    pressAnyKey();
            }
        }
    }

    // ================= ADMIN MENU =================

    public void displayAdminMenu() {
        System.out.println("===== Admin Menu =====");
        System.out.println("1. Open account");
        System.out.println("2. Close account");
        System.out.println("3. View accounts");
        System.out.println("4. Serve next customer");
        System.out.println("5. Undo last transaction");
        System.out.println("6. Dashboard");
        System.out.println("7. Back");
        System.out.print("Enter your choice: ");
    }

    public void adminMenu() {
        while (true) {
            displayAdminMenu();

            if (!input.hasNextInt()) {
                System.out.println("Wrong choice");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    openAccountScreen();
                    break;

                case 2:
                    closeAccountScreen();
                    break;

                case 3:
                    bank.viewAccounts();
                    pressAnyKey();
                    break;

                case 4:
                    System.out.println(bank.serveNextCustomer());
                    pressAnyKey();
                    break;

                case 5:
                    System.out.println(bank.undoLastTransaction());
                    pressAnyKey();
                    break;

                case 6:
                    System.out.println(bank.dashboard());
                    pressAnyKey();
                    break;

                case 7:
                    return;

                default:
                    System.out.println("Wrong choice");
                    pressAnyKey();
            }
        }
    }

    // ================= OPEN ACCOUNT =================

    public void openAccountScreen() {
        while (true) {
            System.out.println("===== Open Account =====");
            System.out.print("Name: ");

            String name = input.nextLine();
            int newAcc = bank.openAccount(name);

            if (newAcc == -1) {
                System.out.println("Invalid name");
                continue;
            }

            System.out.println("Account successfully opened");
            System.out.println("Account Number: " + newAcc);

            while (true) {
                System.out.println("1. Open another account");
                System.out.println("0. Back");
                System.out.print("Enter your choice: ");

                if (!input.hasNextInt()) {
                    System.out.println("Wrong choice");
                    input.nextLine();
                    pressAnyKey();
                    continue;
                }

                int choice = input.nextInt();
                input.nextLine();

                if (choice == 0) {
                    return;
                } else if (choice == 1) {
                    break;
                } else {
                    System.out.println("Wrong choice");
                    pressAnyKey();
                }
            }
        }
    }

    // ================= CLOSE ACCOUNT =================

    public void closeAccountScreen() {
        while (true) {
            System.out.println("===== Close Account =====");
            System.out.print("Enter account number: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid account number");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int accNum = input.nextInt();
            input.nextLine();

            System.out.println(bank.closeAccount(accNum));

            while (true) {
                System.out.println("1. Close another account");
                System.out.println("0. Back");
                System.out.print("Enter your choice: ");

                if (!input.hasNextInt()) {
                    System.out.println("Wrong choice");
                    input.nextLine();
                    pressAnyKey();
                    continue;
                }

                int choice = input.nextInt();
                input.nextLine();

                if (choice == 0) {
                    return;
                } else if (choice == 1) {
                    break;
                } else {
                    System.out.println("Wrong choice");
                    pressAnyKey();
                }
            }
        }
    }

    // ================= CUSTOMER MENU =================

    public void displayCustomerMenu() {
        System.out.println("===== Customer Menu =====");
        System.out.println("1. Join the teller line");
        System.out.println("2. Check balance");
        System.out.println("3. Find transaction");
        System.out.println("4. Back");
        System.out.print("Enter your choice: ");
    }

    public void customerMenu() {
        while (true) {
            displayCustomerMenu();

            if (!input.hasNextInt()) {
                System.out.println("Wrong choice");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    joinTellerLineScreen();
                    break;

                case 2:
                    checkBalanceScreen();
                    break;

                case 3:
                    findTransactionScreen();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Wrong choice");
                    pressAnyKey();
            }
        }
    }

    // ================= JOIN TELLER LINE =================

    public void joinTellerLineScreen() {
        while (true) {
            System.out.println("===== Teller Line =====");
            System.out.print("Enter account number: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid account number");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int accNum = input.nextInt();
            input.nextLine();

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Wrong choice");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            String type;

            if (choice == 1) {
                type = "Deposit";
            } else if (choice == 2) {
                type = "Withdraw";
            } else {
                System.out.println("Wrong choice");
                pressAnyKey();
                continue;
            }

            System.out.print("Enter the amount: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid amount");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int amount = input.nextInt();
            input.nextLine();

            System.out.println(
                    bank.joinTellerLine(accNum, amount, type)
            );

            while (true) {
                System.out.println("1. Continue");
                System.out.println("0. Back");
                System.out.print("Enter your choice: ");

                if (!input.hasNextInt()) {
                    System.out.println("Wrong choice");
                    input.nextLine();
                    pressAnyKey();
                    continue;
                }

                int nextChoice = input.nextInt();
                input.nextLine();

                if (nextChoice == 0) {
                    return;
                } else if (nextChoice == 1) {
                    break;
                } else {
                    System.out.println("Wrong choice");
                    pressAnyKey();
                }
            }
        }
    }

    // ================= CHECK BALANCE =================

    public void checkBalanceScreen() {
        System.out.println("===== Check Balance =====");
        System.out.print("Enter account number: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid account number");
            input.nextLine();
            pressAnyKey();
            return;
        }

        int accNum = input.nextInt();
        input.nextLine();

        System.out.println(bank.checkBalance(accNum));
        pressAnyKey();
    }
    
    public void findTransactionScreen() {
        while (true) {
            System.out.println("===== Find Transaction =====");
            System.out.println("1. Search by account number");
            System.out.println("2. Search by transaction number");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Wrong choice");
                input.nextLine();
                pressAnyKey();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid account number");
                        input.nextLine();
                        pressAnyKey();
                        continue;
                    }

                    int accNum = input.nextInt();
                    input.nextLine();

                    bank.findTransactionByAccount(accNum);
                    pressAnyKey();
                    return;

                case 2:
                    System.out.print("Enter transaction number: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid transaction number");
                        input.nextLine();
                        pressAnyKey();
                        continue;
                    }

                    int transactionNum = input.nextInt();
                    input.nextLine();

                    bank.findTransactionByNumber(transactionNum);
                    pressAnyKey();
                    return;

                default:
                    System.out.println("Wrong choice");
                    pressAnyKey();
            }
        }
    }
}