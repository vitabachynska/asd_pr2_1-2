package classes;
public final class BankAccount {
    private final String accountNumber;
    public String getAccount;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Акаунт не може бути пустим");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Баланс не можке бути від'ємним");
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }
    public String getAccount() {
        return accountNumber;
    }

    public void deposit(double amount){
        if (amount < 0)
            throw new IllegalArgumentException("Сума не може бути від'ємною");
        balance +=amount;
    }

    public void withdraw(double amount){
        if (amount < 0)
            throw new IllegalArgumentException("Сума не може бути від'ємною");
        if (amount > balance)
            throw new IllegalArgumentException("Сума не може перевищувати баланс");
        balance -=amount;
    }
}

