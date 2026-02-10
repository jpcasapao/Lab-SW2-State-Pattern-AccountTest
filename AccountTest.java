public class AccountTest {
    public static void main(String[] args) {

        Account myAccount = new Account("1234", 10000.0);

        myAccount.activate();    // Account is already activated!
        myAccount.suspend();     // Account is suspended!
        myAccount.activate();    // Account is activated!
        myAccount.deposit(1000); // Deposited 1000
        myAccount.withdraw(100); // Withdrew 100
        myAccount.close();       // Account is closed!
        myAccount.activate();    // You cannot activate a closed account!
        myAccount.suspend();     // You cannot suspend a closed account!
        myAccount.withdraw(500); // You cannot withdraw from a closed account!
        myAccount.deposit(1000); // You cannot deposit on a closed account!
    }
}
