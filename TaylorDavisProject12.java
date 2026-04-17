/**
 * Program name- Project 12
 * Author- Taylor Davis
 * Date created- 5/5/2023
 * Program description – Modifies bank Account family classes from project 11. Iplements two new classes: IllegalAmountException
 * and NoSufficientFundsException.
 */

public class TaylorDavisProject12
{
    public static void main(String[] args)
    {
        // Declare array of Account, named accounts of size 4
        Account[] accounts = new Account[4];
        
        // Initialize every element in accounts array using default constructor created by Java
        accounts[0] = new CheckingAccount();
        accounts[1] = new CheckingAccount();
        accounts[2] = new SavingAccount();
        accounts[3] = new SavingAccount();
        
        // Make deposit and withdraw for each account and print out account information
        for(int i = 0; i < 4; i++)
        {
            accounts[i].setId(i + 100);
            System.out.println("accounts[" + i +"] before transactions:\n" + accounts[i].toString());
            
            // Try-catch block that catches any IllegalAmountException or NoSufficientFundsException for deposits and withdraws
            try
            {
                System.out.println("Depositing: " + (-100 + (i * 350)));
                accounts[i].deposit(-100 + (i * 350));
                
                System.out.println("Withdrawing: " + (100 * i));
                accounts[i].withdraw(100 * i);
            }
            catch(IllegalAmountException ex)
            {
                System.out.println(ex);
            }
            catch(NoSufficientFundsException ex)
            {
                System.out.println(ex);
            }
            
            // If account is SavingAccount, call addInterest function to update account balance
            if(accounts[i] instanceof SavingAccount)
            {
                System.out.println("Setting Interest Rate of " + (10 + (i * 1.0)) + " and adding to balance:");
                ((SavingAccount)accounts[i]).setInterestRate(10 + (i * 1.0));
                ((SavingAccount)accounts[i]).addInterest();
            }
            
            System.out.println("accounts[" + i +"] after transactions:");
            System.out.println(accounts[i].toString());
            System.out.println();
        }
    }
}

class Account
{
    private int id;
    private double balance;
    
    // Default constructor for Account class
    public Account(){
        id = 0;
        balance = 0;
    }
    
    // Initializes Account object to id and balance arguments
    public Account(int id, double balance){
        this.id = id;
        this.balance = balance;
    }
    
    // Sets object balance to balance argument
    public void setBalance(double balance){
        this.balance = balance;
    }
    
    // Returns object balance
    public double getBalance(){
        return this.balance;
    }
    
    // Sets objects id to id argument
    public void setId(int id){
        this.id = id;
    }
    
    // Returns object id
    public int getId(){
        return this.id;
    }
    
    // Adds given amount argument to object's balance data member
    public void deposit(double amount) throws IllegalAmountException{
        if(amount < 0)
        {
            throw new IllegalAmountException(amount);
        }
        else
        {
            balance += amount;
        }
    }
    
    // Account class withdraw method is implemented by doing nothing
    public void withdraw(double amount) throws IllegalAmountException, NoSufficientFundsException{
        return;
    }
    
    // Returns string of Account data member information
    @Override
    public String toString(){
        return "Account id: " + id + "\nAccount balance: " + String.format("%.2f",balance);
    }
}

class CheckingAccount extends Account
{
    // Default constructor for CheckingAccount class
    public CheckingAccount()
    {
        //Intentionally blank
    }
    
    // Fulfills the policy that the withdraw amount must be great than 0 and less than or equal to current balance, then
    // subtracts that amount from the balance to set a new balance. If amount does not meet criteria, throws exception.
    @Override
    public void withdraw(double amount) throws IllegalAmountException, NoSufficientFundsException{
        if(amount > 0 && amount <= this.getBalance())
        {
            this.setBalance(this.getBalance() - amount);
        }
        else if(amount < 0)
        {
            throw new IllegalAmountException(amount);
        }
        else
        {
            throw new NoSufficientFundsException(amount);
        }
    }
    
    // Returns string of CheckingAccount data member information
    @Override
    public String toString(){
        return "CheckingAccount id: " + this.getId() + "\nCheckingAccount balance: " + String.format("%.2f",this.getBalance());
    }
}

class SavingAccount extends Account
{
    private double interestRate;
    
    // Default constructor for SavingAccount class
    public SavingAccount()
    {
        // Intentionally blank
    }
    
    // Sets object interestRate to rate argument
    public void setInterestRate(double rate){
        this.interestRate = rate;
    }
    
    // Returns object interestRate
    public double getInterestRate(){
        return this.interestRate;
    }
    
    // Fulfills the policy that the withdraw amount must be great than 0 and minimum balance of account must be 500, then
    // subtracts that amount from the balance to set a new balance, if not it throws corresponding exception
    @Override
    public void withdraw(double amount) throws IllegalAmountException, NoSufficientFundsException{
        if(amount > 0 && this.getBalance() - amount >= 500)
        {
            this.setBalance(this.getBalance() - amount);
        }
        else if(amount < 0)
        {
            throw new IllegalAmountException(amount);
        }
        else
        {
            throw new NoSufficientFundsException(amount);
        }
    }
    
    // The account balance is updated to current balance * (1 + interestRate) where interestRate is in decimal form
    public void addInterest(){
        this.setBalance(this.getBalance() * (1 + (this.interestRate / 100.0)));
    }
    
    // Returns string of SavingAccount data member information
    @Override
    public String toString(){
        return "SavingAccount id: " + this.getId() + "\nSavingAccount balance: " + String.format("%.2f",this.getBalance()) + "\nSavingAccount InterestRate: " + interestRate;
    }
}

class IllegalAmountException extends Exception
{
    private double amount;
    
    // Constructs Exception for IllegalAmount
    public IllegalAmountException(double amount){
        super("Ivalid amount " + String.format("%.2f", amount));
        this.amount = amount;
    }
    
    // Returns Exception amount
    public double getAmount(){
        return amount;
    }
}

class NoSufficientFundsException extends Exception
{
    private double withdrawAmount;
    
    // Constructs Exception for NoSufficientFunds 
    public NoSufficientFundsException(double withdrawAmount){
        super("No sufficient Funds for withdraw of " + String.format("%.2f", withdrawAmount));
        this.withdrawAmount = withdrawAmount;
    }
    
    // Returns withdrawAmount
    public double getWithdrawAmount(){
        return withdrawAmount;
    }
}