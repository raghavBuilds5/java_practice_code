public class calc2 {

    public static void main(String[] args) {

        int a = Integer.parseInt(args[0]);
        String op = args[1];
        int b = Integer.parseInt(args[2]);

        int result;

        if (op.equals("+")) {
            result = sum(a, b);
        } else if (op.equals("-")) {
            result = subtract(a, b);
        } else if (op.equals("*")) {
            result = multiply(a, b);
        } else if (op.equals("/")) {
            result = divide(a, b);
        } else if (op.equals("%")) {
            result = remainder(a, b);
        }else if (op.equals("^")) {
            result = exp(a, b);
        } else {
            System.out.println("Invalid operation");
            return;
        }

        System.out.println(result);
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static int remainder(int a, int b) {
        return a % b;
    }
    public  int exp(int a, int b) {
        return (int)Math.pow(a,b);
    }
}
