import java.util.Scanner;

public class UserInterface {
    private Account[] accounts = new Account[15];
    private int size = 0;
    private int nextAccountNumber = 1001;
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.Menu();
    }
public void Menu(){
    while (true) {
        System.out.println("\nWelcome To The Banking Application!");
        System.out.println("1. Create a new account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. View account details");
        System.out.println("5. Update contact details");
        System.out.println("6. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1){
            createAccount();
        }
        else if (choice == 2){
            moneyDeposit();
        }
        else if (choice == 3){
            moneyWithdrawal();
        }
        else if (choice == 4){
            displayAccountDetails();
        }
        else if (choice == 5){
            updateContactDetails();
        }
        else if (choice == 6){
            System.out.println("Exit.");
            return;
        }
        else {
            System.out.println("Invalid choice. Try again.");
            return;
        }
    }
}
private void createAccount(){
    System.out.print("Enter account holder name: ");
    String name = sc.nextLine();

    System.out.print("Enter initial deposit amount: ");
    double deposit = sc.nextDouble();
    sc.nextLine();

    System.out.print("Enter email address: ");
    String email = sc.nextLine();

    System.out.print("Enter phone number: ");
    String phone = sc.nextLine();

    spaceInArray();
    Account acc = new Account(nextAccountNumber++, name, deposit, email, phone);
    accounts[size++] = acc;
    
    System.out.println("Account created successfully with Account Number: " + acc.getAccountNumber());
    }

private void moneyDeposit() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (acc.deposit(amt)) {
            System.out.println("Deposit successful!");
        }
        else { 
            System.out.println("Deposit not possible.");
        }
    }
private void moneyWithdrawal() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (acc.withdraw(amt)) {
            System.out.println("Withdrawal successful!");
        } 
        else {
            System.out.println("Withdrawal not possible.");
        }
    }
private void displayAccountDetails() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        acc.AccountDetails();
    }
 private void updateContactDetails() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        System.out.print("Enter new phone number: ");
        String phone = sc.nextLine();

        acc.newAccountDetails(email, phone);
        System.out.println("Contact details updated successfully!");
    }
private Account findAccount(int accNo) {
    for (int i = 0; i < size; i++) {
        if (accounts[i].getAccountNumber() == accNo) {
            return accounts[i];
        }
    }
    return null;
}
private void spaceInArray() {
    if (size == accounts.length) {
        Account[] bigger = new Account[accounts.length * 2];
        for (int i = 0; i < accounts.length; i++) {
            bigger[i] = accounts[i];
        }
        accounts = bigger;
    }
}
}

       







