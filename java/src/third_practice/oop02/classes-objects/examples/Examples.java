public class Examples {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Ivan", 100);
        account.deposit(50);
        System.out.println(account.getOwner() + ": " + account.getBalance());
    }

    static class BankAccount {
        private final String owner;
        private int balance;

        BankAccount(String owner, int initialBalance) {
            this.owner = owner;
            this.balance = Math.max(0, initialBalance);
        }

        void deposit(int amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        String getOwner() {
            return owner;
        }

        int getBalance() {
            return balance;
        }
    }
}