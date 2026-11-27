import java.util.Scanner;
public class Task11 {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    String product = sc.nextLine();
    Double price = sc.nextDouble();

    price = Math.round(price * 100.0) / 100.0;

    System.out.println("Товар: " + product + ", " + "Цена: " + price);
  }
}