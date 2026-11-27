public class CoffeBot {
    public static void main(String[] args) {
        int cups = Integer.parseInt(args[0]);
        String cofeeType = args[1];

        int watter = 1000;
        int milk = 500;
        int madeCups = 0;
        int latteCount = 0;

        for (int count = 0; count < cups; count++) {
            if (cofeeType.equals("americano")) {
                if (watter < 200) {
                    break;
                }
                watter -= 200;
                madeCups++;

            } else if (cofeeType.equals("latte")) {
                if (watter < 100 || milk < 100) {
                    break;
                }
                watter -= 100;
                milk -= 100;
                madeCups++;
                latteCount++;
                if (latteCount == 4) {
                    break;
                }

            } else {
                System.out.println("Такого напитка нет");
                break;
            }
        }


        System.out.println("Объем воды:" + " " + watter);
        System.out.println("Объем молока:" + " " + milk);
        System.out.println("Кол-во чашек:" + " " + madeCups);
    }
}