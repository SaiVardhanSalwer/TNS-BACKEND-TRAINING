package exceptionalhandling;

// Custom checked exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// BankAccount class using the custom exception
class BankAccount {
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Available Balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdraw successful! Remaining Balance: " + balance);
    }
}

// Main class
public class CustomException {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        try {
            account.withdraw(6000); // trying to withdraw more than balance
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            account.withdraw(3000); // valid withdrawal
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

