public class Main{
    public static void main(String[] args) {

        Bank Ibank = new Bank();

        BankAccount account1 = Ibank.openAccount("Ильназ", 100000);
        BankAccount account2 = Ibank.openAccount("Пётр", 2000);

        Ibank.deposit("10001", 50000);
        Ibank.withdraw("10002", 1000);
        Ibank.transfer("10001", "10002", 200);

        Ibank.showTransactions();

        IO.println("Баланс Ильназа: " + account1.getBalance());
        IO.println("Баланс Петра: " + account2.getBalance());
    }
}