package classes;
public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("123456qsd", 1000.0);
        System.out.println("Початковий баланс: " + account.getBalance());

        account.deposit(500);
        System.out.println("Після вкладу: " + account.getBalance());

        account.withdraw(300);
        System.out.println("Після зняття: " + account.getBalance());

        // Спроби "зламати" клас, покласти від'ємну суму, зняти більше, ніж є
        try {
            account.deposit(-100);
            //System.out.println("Після вкладу: " + account.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            account.withdraw(5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            account.withdraw(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
        try {
            new BankAccount(null, 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new BankAccount("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
