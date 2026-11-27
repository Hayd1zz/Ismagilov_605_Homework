import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        int countSentence = sentence.trim().split("\\s+").length;       // убрал проблемы "\\s+" все пробелы

        System.out.println("Кол-во слов в предложении: " + countSentence);
    }
}