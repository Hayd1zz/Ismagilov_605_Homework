import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String number = "";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if ((c >= '0' && c <= '9') || c == '.' || c == ',') {
                number += c;
            } else {
                if (number.length() != 0) {
                    System.out.println(number);
                    number = "";
                }
            }
        }
        if (number.length() != 0) {
            System.out.println(number);
        }
    }
}