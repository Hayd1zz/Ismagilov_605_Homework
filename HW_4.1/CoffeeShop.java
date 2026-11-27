import java.util.Scanner;
public class CoffeeShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int espresso = 150;
        int americano = 170;
        int cappuccino = 220;
        int latte = 250;
        int blackTea = 120;

        System.out.println("""
                ===== Меню "Java Brew" =====
                1. Эспрессо .......... %s руб.
                2. Американо ......... %s руб.
                3. Капучино .......... %s руб.
                4. Латте ............. %s руб.
                5. Чай чёрный ........ %s руб.
                ============================
                """.formatted(espresso,americano,cappuccino,latte,blackTea));

        System.out.print("Выберите напиток: ");
        int numberCoffee = sc.nextInt();
        int price;
        String promo = "javafan";
        int priceTotal;
        int paid = 0; // внес
        String NameCoffee = "";
        int priceDiscont = 0; //стоимость скидона

        switch (numberCoffee) {
            case 1:
                System.out.println("+=+Вы выбрали экспрессо+=+");
                price = 150;
                NameCoffee = "Экспрессо";
                break;
            case 2:
                System.out.println("+=+Вы выбрали американо+=+");
                price = 170;
                NameCoffee = "Американо";
                break;
            case 3:
                System.out.println("+=+Вы выбрали капучино+=+");
                price = 220;
                NameCoffee = "Капучино";
                break;
            case 4:
                System.out.println("+=+Вы выбрали латте+=+");
                price = 250;
                NameCoffee = "Латте";
                break;
            case 5:
                System.out.println("+=+Вы выбрали чай чёрный+=+");
                price = 120;
                NameCoffee = "Чай черный";
                break;
            default:
                System.out.println("Такого напитка нет");
                return;
        }
        System.out.println("============================");

        System.out.print("===Выберите кол-во порций: ");
        int countCoffee = sc.nextInt();
        if (countCoffee >= 10) {
            System.out.println("==Для больших заказов обратитесь к бариста==");
            return;
        }
        System.out.println("============================");

        System.out.println("===У вас есть промокод?===\n" +
                "1)Да.....\n" +
                "2)Нет.....");
        System.out.print("Выберите вариант: ");
        int promoCheck = sc.nextInt();
        System.out.println("============================");

        if (promoCheck == 1) {
            System.out.print("===Введите промокод: ");
            String promUser = sc.next();
            promUser = promUser.trim();

            if (promo.equalsIgnoreCase(promUser)) {
                System.out.println("======Промокод введён!======");
                int priceBeforeDiscount = price * countCoffee; //цена до скидки
                priceDiscont = (int) (priceBeforeDiscount * 0.2); // сумма скидки в рб
                priceTotal = priceBeforeDiscount - priceDiscont; //оплата после скидки
            } else {
                System.out.println("======Промокод не найден======");
                priceTotal = price * countCoffee;
            }
        } else {
            priceTotal = price * countCoffee;
        }

        while (paid < priceTotal) {
            System.out.print("Внесите купюру: ");
            int money = sc.nextInt();

            if (money > 0 && money % 10 == 0) {
                paid += money; // внессеные + еще
                System.out.println("Осталось: " + Math.max(0, priceTotal - paid) + " руб.");
            } else {
                System.out.println("Дайте купюру кратную 10");
            }
        }
        int one = (price * countCoffee);

        int three = (paid - priceTotal);

        String check = """ 
                ===== ЧЕК Java Brew =====
                %s x %s .............%s руб
                %s
                ---------------------------
                Итого: ................%s руб.
                Внесено: ..............%s руб.
                Сдача: ................%s руб.
                ============================
                Спасибо за заказ! Ждём вас снова!
                """.formatted(NameCoffee,countCoffee,one,priceDiscont > 0 ? "Промокод JAVAFAN ........ -" + priceDiscont + " руб" : "",priceTotal,paid,three);
        System.out.println(check);
    }
}
/*
===== ЧЕК \"Java Brew\" =====\n" +
NameCoffee + " x " + countCoffee + " ............. " +
        (price * countCoffee) + " руб.\n" +
        (priceDiscont > 0
        ? "Промокод JAVAFAN ...... -" + priceDiscont + " руб.\n"
        : "") +
        "---------------------------\n" +
        "Итого: ................ " + priceTotal + " руб.\n" +
        "Внесено: .............. " + paid + " руб.\n" +
        "Сдача: ................ " + (paid - priceTotal) + " руб.\n" +
        "============================\n" +
        "Спасибо за заказ! Ждём вас снова!*/
