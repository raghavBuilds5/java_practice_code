public class Polar {
    public static void main(String[] args) {
        int x = Integer.parseInt(args[0]);
        int y;

        if (args[1].equals(",")) {
            y = Integer.parseInt(args[2]); // case: x , y
        } else {
            y = Integer.parseInt(args[1]); // case: x y
        }

        double r = Math.sqrt(x * x + y * y);
        double theta = Math.toDegrees(Math.atan2(y, x));

        System.out.println("cartesian coords (" + x + "," + y + ") -> polar (" + r + "," + theta + ")");
    }
}
