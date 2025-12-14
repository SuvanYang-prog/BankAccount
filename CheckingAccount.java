public class CheckingAccount extends BankAccount {

    private double interestRate;

    // Constructor
    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    // Overdraft withdrawal with $30 fee
    public void processWithdrawal(double amount) {
        if (amount > balance) {
            System.out.println("Overdraft! Applying $30 fee.");
            balance -= (amount + 30);
        } else {
            balance -= amount;
        }

        System.out.println("New Balance: $" + balance);
    }

    // Display account info including interest rate
    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
