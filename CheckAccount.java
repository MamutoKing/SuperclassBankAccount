//CheckAccount, subclass to BankAccount
//Adds interest rates, Overdraft fees, and a Display all function

public class CheckAccount extends BankAccount {

    //Subclass specific information/variables

    private double interestRate;

    private static final double OVERDRAFT_FEE = 30.00;

    public CheckAccount(){
        super();
        interestRate = 0.0;
    }

    //Setters and Getters

    public void setInterestRate(double interestRate){
        this.interestRate = interestRate;
    }
    public double getInterestRate(){
        return interestRate;
    }

    //makeWithdrawl() -- 
    //if not overdraft = Perform normal withdrawl
    //if withdrawl w/ overdraft = Perform withdrawl - &30 overdraft fee
    
    public void makeWithdrawl(double amount){

        //if-else statement to check for overdraft

        if(amount <= getBalance()){

            withdrawl(amount);

            System.out.printf(
                "withdrawl: $%.2f%n", 
                amount
            );
            System.out.printf(
                "New Balance: $%.2f%n",
                getBalance()
            );
        }
        else {
            withdrawl(amount + OVERDRAFT_FEE);

            System.out.printf(
                "Withdrawl: $%.2f%n",
                amount
            );
            
            System.out.printf(
                "Overdraft Fee: $%.2f%n",
                OVERDRAFT_FEE
            );

            System.out.println(
                "A $30.00 overdraft fee has been added to your withdrawl"
            );

            System.out.printf(
                "New Balance: $%.2f%n",
                getBalance()
            );
        }
    }
    public void displayAccount() {

        System.out.println("---------------------------");
        System.out.println("      Checking Account");
        System.out.println("---------------------------");

        System.out.printf(
            "Name: %s%n",
            getFirstName(),
            getLastName()
        );

        System.out.printf(
            "AccountID: %d%n",
            getAccountID()
        );

        System.out.printf(
            "Balance: $%.2f%n",
            getBalance()
        );

        System.out.printf(
            "Interest Rate: %.2f%%%n",
            getInterestRate()
        );

        System.out.println("---------------------------");
    }
}