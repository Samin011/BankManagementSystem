public class SavingsAccount extends BankAccount {
    private boolean active;

    public SavingsAccount(String customerName, int accountNumber, double balance, double rate) {
        super(customerName, accountNumber, balance, rate);
        active = balance >= 25;
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        if (balance >= 25) {
            active = true;
        }
    }

    @Override
    public void withdraw(double amount) {
        if (!active) {
            return;
        }

        if (balance - amount >= 25) {
            balance -= amount;
            numWithdrawals++;
        } else {
            active = false;
        }
    }

    @Override
    public void monthlyProcess() {
        if (numWithdrawals > 4) {
            monthlyServiceCharges += (numWithdrawals - 4);
        }

        super.monthlyProcess();

        active = balance >= 25;
    }

    public boolean isActive() {
        return active;
    }
}
