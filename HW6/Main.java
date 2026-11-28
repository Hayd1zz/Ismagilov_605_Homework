
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("Сколько счетов открыть?");
        int count = scanner.nextInt();
        scanner.nextLine();

        // Создание счетов
        for (int i = 0; i < count; i++) {
            System.out.println("Имя владельца:");
            String owner = scanner.nextLine();

            System.out.println("Начальный баланс:");
            double balance = scanner.nextDouble();
            scanner.nextLine();

            bank.openAccount(owner, balance);
        }

        // Выбор операции
        System.out.println("\n1 - Пополнение");
        System.out.println("2 - Снятие");
        System.out.println("3 - Перевод");
        System.out.println("Выберите операцию:");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.println("Номер счёта:");
            int number = scanner.nextInt();

            System.out.println("Сумма пополнения:");
            double amount = scanner.nextDouble();

            bank.deposit(String.valueOf(10000 + number), amount);
        }

        else if (choice == 2) {
            System.out.println("Номер счёта:");
            int number = scanner.nextInt();

            System.out.println("Сумма снятия:");
            double amount = scanner.nextDouble();

            bank.withdraw(String.valueOf(10000 + number), amount);
        }

        else if (choice == 3) {
            System.out.println("Номер счёта отправителя:");
            int from = scanner.nextInt();

            System.out.println("Номер счёта получателя:");
            int to = scanner.nextInt();

            System.out.println("Сумма перевода:");
            double amount = scanner.nextDouble();

            bank.transfer(
                    String.valueOf(10000 + from),
                    String.valueOf(10000 + to),
                    amount
            );
        }

        else {
            System.out.println("Неправильный выбор!");
        }

        // Чек
        System.out.println("\n===== ИСТОРИЯ ОПЕРАЦИЙ =====");
        bank.showTransactions();

        System.out.println("\n===== ИТОГОВЫЕ БАЛАНСЫ =====");

        for (int i = 0; i < count; i++) {
            BankAccount account = bank.findAccount(
                    String.valueOf(10001 + i)
            );

            if (account != null) {
                System.out.println(
                        account.getOwner() + ": " + account.getBalance()
                );
            }
        }

        scanner.close();
    }
}
