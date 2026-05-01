import static org.junit.Assert.*;
import org.junit.Test;

public class BankAccountTest {

    @Test
    public void testDeposit() {
        BankAccount acc = new BankAccount("John", 1, 100, 0.05);
        acc.deposit(50);
        assertEquals(150, acc.getBalance(), 0.01);
    }

    @Test
    public void testWithdraw() {
        BankAccount acc = new BankAccount("John", 1, 100, 0.05);
        acc.withdraw(40);
        assertEquals(60, acc.getBalance(), 0.01);
    }

    @Test
    public void testInterest() {
        BankAccount acc = new BankAccount("John", 1, 1200, 0.12);
        acc.calculateInterest();
        assertEquals(1212, acc.getBalance(), 0.01);
    }

    @Test
    public void testSavingsActive() {
        SavingsAccount acc = new SavingsAccount("Mike", 2, 30, 0.05);
        assertTrue(acc.isActive());
    }

    @Test
    public void testSavingsInactive() {
        SavingsAccount acc = new SavingsAccount("Mike", 2, 20, 0.05);
        assertFalse(acc.isActive());
    }
}
