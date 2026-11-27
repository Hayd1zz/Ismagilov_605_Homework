import java.util.Scanner;
public class Task10 {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String checEmail = sc.nextLine();

    boolean typeEmail = checEmail.matches("[a-zA-Z0-9]+\\.[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}");

    if (typeEmail) {
      System.out.println("Такой тип почты существует");
    } else {
      System.out.println("Тип почты не существует");
    }
  }
}