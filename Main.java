public class Main {
    public static void main(String[] args) {
        BankAccount ganeshAcc = new BankAccount("ACC101", "Ganesh", 5000.0);
        BankAccount savingsAcc = new BankAccount("ACC102", "Ganesh Savings", 2000.0);
        TransactionService service = new TransactionService();

        try {
            service.deposit(ganeshAcc, 1500.0);
            service.transfer(ganeshAcc, savingsAcc, 2000.0);
            double interest = InterestCalculator.calculateAnnualInterest(savingsAcc.getBalance(), 4.5);
            System.out.println("Main Balance: $" + ganeshAcc.getBalance());
            System.out.println("Savings Balance: $" + savingsAcc.getBalance() + " | Annual Interest: $" + interest);
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }
    }
}
