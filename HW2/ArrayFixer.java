import java.util.Arrays;
public class ArrayFixer {

    public static void main(String[] args) {
        ArrayFixer app = new ArrayFixer();
        app.startApp(); // Создаю объект, чтобы вызвать нестатический startApp()
    }

    public ArrayFixer() {
        System.out.println("Инициализация системы...");
    }

    public void startApp() {
        int[] currentData = {10, 20, 30};
        int[] backupData = {10, 20, 30};

        System.out.println("Проверка резервной копии:");
        if (Arrays.equals(currentData,backupData)) { // сравнивает содержимое а не объекты
            System.out.println("Данные совпадают. Резервная копия актуальна.");
        } else {
            System.out.println("Внимание! Данные рассинхронизированы.");
        }

        int[] multipliers = new int[5]; // 5 элементов, а не вызать метод передать ему 5
        System.out.println("Подготовка коэффициентов завершена.");

        System.out.println("Умножение текущих данных...");
        for (int i = 0; i < currentData.length; i++) { // длина массива 4, но эл-т нач. с 0
            currentData[i] = currentData[i] * 2;
        }

        int totalSum = 0; // к нему нужно было прибавить что-то, но без = 0 этого не получилось бы
        for (int i = 0; i < currentData.length; i++) {
            totalSum = totalSum + currentData[i];
        }
        System.out.println("Общая сумма после умножения: " + totalSum);

        System.out.println("Размер обработанного массива: " + currentData.length);
        // из-за скобок вызывался метод, а не длина массива
    }
}
