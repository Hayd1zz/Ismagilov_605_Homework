import java.util.Scanner;
public class Task6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        if (str1.compareToIgnoreCase(str2) == 0)
            System.out.println("Строки равны");
        else
            System.out.println("Строки не равны");

    }
}