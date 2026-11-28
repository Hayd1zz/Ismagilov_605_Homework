public class Transaction {
    private String type; //тип + ИЛИ -
    private double amount; //сумма
    private BankAccount fromAccount; // с какого
    private BankAccount toAccount; // на какой
    private boolean successful; //проверка прошло ли
    public Transaction(String type, double amount,
                       BankAccount fromAccount,
                       BankAccount toAccount,
                       boolean successful) {

        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.successful = successful;
    }
    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public BankAccount getFromAccount() {
        return fromAccount;
    }

    public BankAccount getToAccount() {
        return toAccount;
    }

    public boolean isSuccessful() {
        return successful;
    }
}
