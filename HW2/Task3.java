import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = scanner.next();
        int ln = word.length();
        for (int i = 0; i < word.length(); i++) {
            int count = 0;
            char a = word.charAt(i);
            for (int j = 0; j < word.length(); j++) {
                if (a == word.charAt(j)) {
                    count += 1;
                }
                if (count > 1) {
                    break;
                }

            }if (count == 1){
                System.out.println(a);
                return;
            }
        }
    }
}