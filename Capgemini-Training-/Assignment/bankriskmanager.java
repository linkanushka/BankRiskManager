class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class ExceedsLimitException extends Exception {
    public ExceedsLimitException(String message) {
        super(message);
    }
}

class AccountInactiveException extends Exception {
    public AccountInactiveException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}




class BankAccount {

    private double balance;
    private boolean isActive;

    public BankAccount(double balance, boolean isActive) {
        this.balance = balance;
        this.isActive = isActive;
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
                   ExceedsLimitException,
                   AccountInactiveException,
                   InsufficientBalanceException {

        validateAmount(amount);
        validateAccountStatus();
        validateBalance(amount);

        balance -= amount;

        System.out.println("   ✔ Withdrawal Successful!");
        System.out.println("   Remaining Balance: ₹" + balance);
    }

    private void validateAmount(double amount)
            throws InvalidAmountException, ExceedsLimitException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than ₹0.");
        }

        if (amount > 50000) {
            throw new ExceedsLimitException("Maximum withdrawal limit is ₹50,000.");
        }
    }

    private void validateAccountStatus()
            throws AccountInactiveException {

        if (!isActive) {
            throw new AccountInactiveException("Account is inactive.");
        }
    }

    private void validateBalance(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
    }
}



public class BankWithdrawalSystem {

    public static void main(String[] args) {

       
        System.out.println("      BANK WITHDRAWAL SIMULATION      ");
       

        
        testTransaction(new BankAccount(30000, true), 60000);   
        testTransaction(new BankAccount(30000, true), -500);    
        testTransaction(new BankAccount(30000, false), 10000);  
        testTransaction(new BankAccount(30000, true), 40000);    
        testTransaction(new BankAccount(30000, true), 20000);   

        System.out.println("\nAll test cases executed successfully.");
    }

   
    public static void testTransaction(BankAccount account, double amount) {

        
        System.out.println("Attempting withdrawal of ₹" + amount);

        try {
            account.withdraw(amount);
        }

        catch (InvalidAmountException |
               ExceedsLimitException |
               AccountInactiveException |
               InsufficientBalanceException e) {

            System.out.println("   Transaction Failed: " + e.getMessage());
        }

        finally {
            System.out.println("   → Transaction Attempt Completed.\n");
        }
    }
}
