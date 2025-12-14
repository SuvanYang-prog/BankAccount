public class TestBank {

    public static void main(String[] args) {

        // Create a checking account
        CheckingAccount ca = new CheckingAccount(1.5);

        // Set account details
        ca.setFirstName("Jane");
        ca.setLastName("Smith");
        ca.setAccountID(12345);

        // Test deposits
        ca.deposit(200);
        ca.displayAccount();

        // Test normal withdrawal
        System.out.println("\nWithdrawing $50...");
        ca.processWithdrawal(50);
        ca.displayAccount();

        // Test overdraft
        System.out.println("\nWithdrawing $300 (overdraft)...");
        ca.processWithdrawal(300);
        ca.displayAccount();
    }
}
