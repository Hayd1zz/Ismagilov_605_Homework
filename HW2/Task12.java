import java.util.Scanner;
public class Task12 {
    public static void main(String... args){
      Scanner sc = new Scanner(System.in);
      String[] text = {"текст", "игра", "куб"};
      String result = "";
      for (int i = 0; i < text.length; i++){
        result += text[i] + ";";
      }
      System.out.println(result);
    }
}