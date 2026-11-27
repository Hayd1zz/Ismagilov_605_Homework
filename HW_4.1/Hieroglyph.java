import java.util.Scanner;
public class Hieroglyph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] symbol = str.toCharArray();

        System.out.println(symbol);

        for (int i = 0; i < symbol.length; i++) {
            if ((i + 1) % 5 == 0) {
                symbol[i] = '&';
            }
        }
        String str2 = String.valueOf(symbol);
        System.out.println(str2);
    }
}




















/*
import java.util.Scanner;
public class Hieroglyph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String stone = sc.nextLine();
        for (int i = 0; i < stone.length(); i++) {
            if (stone.charAt(i + 1) % 5 == 0) {
                stone.replace('i','&');
            } else {
                System.out.print(i);
            }
        }
        System.out.println(stone);
    }
}*/
