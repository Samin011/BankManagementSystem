public class Main {
    public static void main(String[] args) {

        BankManager manager = new BankManager();

        SavingsAccount acc1 = new SavingsAccount("Alice", 1001, 500, 0.05);
        SavingsAccount acc2 = new SavingsAccount("Bob", 1002, 100, 0.04);

        manager.addAccount(acc1);
        manager.addAccount(acc2);

        acc1.deposit(200);
        acc1.withdraw(100);

        acc2.withdraw(50);
        acc2.deposit(75);

        acc1.monthlyProcess();
        acc2.monthlyProcess();

        System.out.println("=== ALL ACCOUNTS ===");
        System.out.println(manager.displayAccounts());
    }
}
