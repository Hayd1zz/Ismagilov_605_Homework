public class BankAccount {
    private String owner;
    private double balance;
    private String accountNumber;

    public BankAccount(String owner, double balance, String accountNumber){
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }
        if (owner == null || owner.isEmpty()) {
            throw new IllegalArgumentException("Имя владельца не может быть пустым");
        }
        if (accountNumber == null || accountNumber.isEmpty() || accountNumber.equals("0")) {
            throw new IllegalArgumentException("Некорректный номер счёта");
        }

        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    public String getOwner(){
        return owner;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount){
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть больше нуля");
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть больше нуля");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Недостаточно средств на счёте");
        }
        balance = balance - amount;
    }
}