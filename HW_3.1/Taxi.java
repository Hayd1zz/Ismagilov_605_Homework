public class Taxi{
    public static void main(String[] args){    // 2 арг: дальность(км) / вип или нет
        int distance = Integer.parseInt(args[0]);
        boolean isVip = Boolean.parseBoolean(args[1]);

        int cost = 0;
        for (int kilometr = 1;kilometr <= distance;kilometr++) {

            if (kilometr % 3 != 0) {
                cost += 50;
            }
        }
        if (isVip && distance > 5) {
            cost = cost - cost * 20 / 100;
        }
        System.out.println(cost);
    }
}