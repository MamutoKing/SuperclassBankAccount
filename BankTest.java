//BankTest is a test class for 
//part 1) BankAccount &
//part 2) CheckAccount

public class BankTest{
    public static void main(String[] args){

        //PART 1

        System.out.println("---------------------------");
        System.out.println("      Bank Account");
        System.out.println("---------------------------");

        //Create a Bank Account object

        BankAccount account = new BankAccount();

        //Generic Customer Info

        account.setFirstName("Cameron");
        account.setLastName("Churchill-Medina");
        account.setAccountID(1001);

        //deposit

        account.deposit(5000.00);

        //Withdrawl

        account.withdrawl(250.00);

        //Display Account information

        System.out.println("\nBank Account Summary:");
        account.accountSummary();

        //PART 2

        System.out.println("---------------------------");
        System.out.println("      Checking Account");
        System.out.println("---------------------------");

        //Create a Checking Account object

        CheckAccount checking = new CheckAccount();

        checking.setFirstName("Deisy");
        checking.setLastName("Churchill-Medina");
        checking.setAccountID(1129);

        //Set Interest Rate

        checking.setInterestRate(3.25);

        //Deposit

        checking.deposit(500.00);

        //Display Information

        System.out.println("\nChecking Account:");

        checking.displayAccount();

        //Test Normal Withdrawl
    
        System.out.println ("\nNormal withdrawl:");
        checking.makeWithdrawl(100.00);

        //Test Overdraft Withdrawl

        System.out.println("\nOverdraft Withdrawl:");
        checking.makeWithdrawl(415.00);

        //Final Account Balance Display

        System.out.println("\nFinal Checking Account:");

        checking.displayAccount();
    }
}