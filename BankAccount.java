public class BankAccount {
    protected String customerName;
    protected int accountNumber;
    protected double balance;
    protected double annualInterestRate;
    protected int numDeposits;
    protected int numWithdrawals;
    protected double monthlyServiceCharges;

    public BankAccount(String customerName, int accountNumber, double balance, double annualInterestRate) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            numDeposits++;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            numWithdrawals++;
        }
    }

    public void calculateInterest() {
        double monthlyInterest = (annualInterestRate / 12) * balance;
        balance += monthlyInterest;
    }

    public void monthlyProcess() {
        balance -= monthlyServiceCharges;
        calculateInterest();
        numDeposits = 0;
        numWithdrawals = 0;
        monthlyServiceCharges = 0;
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String toString() {
        return "Account Number: " + accountNumber +
               " | Customer: " + customerName +
               " | Balance: $" + String.format("%.2f", balance);
    }
}