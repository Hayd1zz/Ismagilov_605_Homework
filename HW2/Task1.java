import java.util.Scanner;
public class Task1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        for (int i=0; i < word.length() / 2; i++) {
            char a  = word.charAt(i);
            char b = word.charAt(word.length() - i - 1);
            if (a != b) {
                System.out.println("Не палиндром");
                System.exit(i);
            }
        }
        System.out.println("Палиндром");
    }
}