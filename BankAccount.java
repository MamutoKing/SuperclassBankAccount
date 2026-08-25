/**
 * BankAccount
 */
public class BankAccount {

    //Instance Variables -- private to protect the data
    
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    //Constructor -- new accounts start with a 0.00 balance
    
    public BankAccount(){
        balance = 0.0;
    }

    //Deposit -- Adds to the balance

    public void deposit(double amount){
        balance += amount;
    }

    //Withdrawl -- Subtracts from the balance

    public void withdrawl(double amount){
        balance -= amount;
    }

    //Setters and Getters

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setAccountID(int accountID){
        this.accountID = accountID;
    }

    public int getAccountID(){
        return accountID;
    }

    public double getBalance(){
        return balance;
    }

    //Display account summary

    public void accountSummary(){
        System.out.printf(
            "Name: %s %s%n" +
            "Account ID: %d%n" + 
            "Balance: $%.2f%n",
            firstName,
            lastName,
            accountID,
            balance
        );
    }
}
