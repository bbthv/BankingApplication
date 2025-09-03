public class Account{
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private String email;
    private String phoneNumber;

public Account(int accountNumber, String accountHolderName, double initialDeposit, String email, String phoneNumber){
    this.accountNumber = accountNumber;
    this.accountHolderName = accountHolderName;
    this.balance = initialDeposit;
    this.email = email;
    this.phoneNumber = phoneNumber;
}
public int getAccountNumber(){
    return accountNumber;
}
public boolean deposit(double money){
    if (money > 0) {
        balance += money;
        return true;
    }
    return false;
}
public boolean withdraw(double money){
    if (money > 0 && money <= balance){
        balance -= money;
        return true;
    }
    return false;
}
public void AccountDetails(){
    System.out.println("--ACCOUNT DETAILS--");
    System.out.println("Account Number" + accountNumber);
    System.out.println("Holder Name" + accountHolderName);
    System.out.println("Balance" + balance);
    System.out.println("Email" + email);
    System.out.println("Phone Number" + phoneNumber);
    }
public void newAccountDetails(String newEmail, String newPhoneNumber){
    this.email = newEmail;
    this.phoneNumber = newPhoneNumber;
        }
}

