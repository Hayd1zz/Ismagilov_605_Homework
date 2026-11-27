
import java.util.Scanner;
public class Hm7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String numberPhone = sc.nextLine();
        char symbol = numberPhone.charAt(0);

        String type1 = "\\+7 \\(\\d{3}\\) \\d{3}-\\d{2}-\\d{2}";
        String type2 = "8\\d{10}";

        System.out.println("[" + numberPhone + "]");

        if (numberPhone.length() == 18 && numberPhone.matches(type1)) {
            System.out.println("Строка соответствует 1 типу Российского номера телефона");
        } else if (numberPhone.length() == 11 && numberPhone.matches(type2)) {
            System.out.println("Строка соответствует 2 типу Российского номера телефона");
        } else {
            System.out.println("Данный номер не соответствует Российскому номеру телефона");
        }
    }
}





/*
import java.util.Scanner;
public class Hm7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String numberPhone = sc.nextLine();

        if (numberPhone.length() == 18) {
            if (numberPhone.charAt(0) == '+' &&
                    numberPhone.charAt(1) == '7' &&
                    numberPhone.charAt(2) == ' ' &&
                    numberPhone.charAt(3) == '(' &&
                    numberPhone.charAt(7) == ')' &&
                    numberPhone.charAt(8) == ' ' &&
                    numberPhone.charAt(12) == '-' &&
                    numberPhone.charAt(15) == '-') {

                System.out.println("Строка соответствует 1 типу Российского номера телефона");

            } else {
                System.out.println("Данный номер не соответствует Российскому номеру телефона");
            }

        } else if (numberPhone.length() == 11) {
            if (numberPhone.charAt(0) == '8') {
                System.out.println("Строка соответствует 2 типу Российского номера телефона");
            } else {
                System.out.println("Данный номер не соответствует Российскому номеру телефона");
            }

        } else {
            System.out.println("Данный номер не соответствует Российскому номеру телефона");
        }
    }
}*/
