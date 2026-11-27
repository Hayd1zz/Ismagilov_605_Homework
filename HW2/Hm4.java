import java.util.Scanner;
public class Hm4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();
        String result = word.replace('а', '@');
        System.out.println(result);
    }
}