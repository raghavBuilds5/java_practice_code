public class trig2 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java trig2 <value>");
            System.out.println("Value must be between -1 and 1 for asin/acos");
            return;
        }

        double value = Double.parseDouble(args[0]);

        if (value < -1 || value > 1) {
            System.out.println("Error: Value must be between -1 and 1 for asin and acos.");
            return;
        }

        double asin = Math.toDegrees(Math.asin(value));
        double acos = Math.toDegrees(Math.acos(value));
        double atan = Math.toDegrees(Math.atan(value));

        System.out.println("Input value : " + value);
        System.out.println("asin(" + value + ") = " + asin + " degrees");
        System.out.println("acos(" + value + ") = " + acos + " degrees");
        System.out.println("atan(" + value + ") = " + atan + " degrees");
    }
}
