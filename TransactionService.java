public class TransactionService {
    public void deposit(BankAccount account, double amount) {
        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);
            System.out.println("Deposited $" + amount + " to " + account.getHolderName());
        }
    }

    public void withdraw(BankAccount account, double amount) throws InsufficientFundsException {
        if (amount > account.getBalance()) {
            throw new InsufficientFundsException("Insufficient funds for " + account.getHolderName());
        }
        account.setBalance(account.getBalance() - amount);
        System.out.println("Withdrew $" + amount + " from " + account.getHolderName());
    }

    public void transfer(BankAccount from, BankAccount to, double amount) throws InsufficientFundsException {
        withdraw(from, amount);
        deposit(to, amount);
        System.out.println("Transferred $" + amount + " from " + from.getHolderName() + " to " + to.getHolderName());
    }
}
