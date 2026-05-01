import java.util.ArrayList;

public class BankManager {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public BankAccount findAccount(int accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public int totalAccounts() {
        return accounts.size();
    }

    public String displayAccounts() {
        String result = "";

        for (BankAccount acc : accounts) {
            result += acc.toString() + "\n";
        }

        return result;
    }
}
