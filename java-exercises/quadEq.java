public class quadEq {
    public static void main(String[] args) {
        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        double c = Double.parseDouble(args[2]);

        if (a == 0) {  // linear case
            if (b == 0)
                System.out.println(c == 0 ? "Infinite solutions" : "No solution");
            else
                System.out.println("One solution: " + (-c / b));
            return;
        }

        double d = b*b - 4*a*c;

        if (d < 0)
            System.out.println("No real solutions");
        else if (d == 0)
            System.out.println("One solution: " + (-b / (2*a)));
        else
            System.out.println("Two solutions: " +
                ((-b + Math.sqrt(d)) / (2*a)) + ", " +
                ((-b - Math.sqrt(d)) / (2*a)));
    }
}
