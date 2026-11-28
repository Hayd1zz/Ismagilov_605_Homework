public class Bank {
    private BankAccount[] accounts;
    private Transaction[] transactions;

    private int accountCount;
    private int transactionCount;

    public Bank() {
        accounts = new BankAccount[100];
        transactions = new Transaction[500];

        accountCount = 0;
        transactionCount = 0;
    }

    // Открытие счёта
    public BankAccount openAccount(String owner, double initialBalance) {

        String accountNumber = String.valueOf(10001 + accountCount);

        try {
            BankAccount account = new BankAccount(
                    owner,
                    initialBalance,
                    accountNumber
            );

            accounts[accountCount] = account;
            accountCount++;

            return account;

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return null;
        }
    }

    // Поиск счёта
    public BankAccount findAccount(String accountNumber) {

        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }

        return null;
    }

    // Пополнение счёта
    public void deposit(String accountNumber, double amount) {

        try {
            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                throw new IllegalArgumentException("Счёт не найден");
            }

            account.deposit(amount);

            recordTransaction("DEPOSIT", amount, null, account, true);

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    // Снятие денег
    public void withdraw(String accountNumber, double amount) {

        try {
            BankAccount account = findAccount(accountNumber);

            if (account == null) {
                throw new IllegalArgumentException("Счёт не найден");
            }

            account.withdraw(amount);

            recordTransaction("WITHDRAW", amount, account, null, true);

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    // Перевод между счетами
    public void transfer(String fromAccountNumber,
                         String toAccountNumber,
                         double amount) {

        try {
            BankAccount fromAccount = findAccount(fromAccountNumber);
            BankAccount toAccount = findAccount(toAccountNumber);

            if (fromAccount == null || toAccount == null) {
                throw new IllegalArgumentException(
                        "Один или оба счёта не найдены"
                );
            }

            if (fromAccount == toAccount) {
                throw new IllegalArgumentException(
                        "Нельзя переводить деньги самому себе"
                );
            }

            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            recordTransaction(
                    "TRANSFER",
                    amount,
                    fromAccount,
                    toAccount,
                    true
            );

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    // Запись операции в историю
    private void recordTransaction(String type,
                                   double amount,
                                   BankAccount fromAccount,
                                   BankAccount toAccount,
                                   boolean successful) {

        Transaction transaction = new Transaction(
                type,
                amount,
                fromAccount,
                toAccount,
                successful
        );

        transactions[transactionCount] = transaction;
        transactionCount++;
    }
    public void showTransactions() {
        for (int i = 0; i < transactionCount; i++) {

            Transaction transaction = transactions[i];

            System.out.println("Тип операции: " + transaction.getType());
            System.out.println("Сумма: " + transaction.getAmount());

            if (transaction.getFromAccount() != null) {
                System.out.println("Откуда: " +
                        transaction.getFromAccount().getAccountNumber());
            }

            if (transaction.getToAccount() != null) {
                System.out.println("Куда: " +
                        transaction.getToAccount().getAccountNumber());
            }

            System.out.println("Успешно: " + transaction.isSuccessful());
            System.out.println("-------------------------");
        }
    }
}
