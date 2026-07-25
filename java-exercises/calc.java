public class calc {
    public static void main(String[] args) {

        String operation = args[0];
        int a = Integer.parseInt(args[1]);
        int b = Integer.parseInt(args[2]);

        int result;

        if (operation.equals("add")) {
            result = a + b;
        } else if (operation.equals("sub")) {
            result = a - b;
        } else if (operation.equals("mul")) {
            result = a * b;
        } else if (operation.equals("div")) {
            result = a / b;
        } else if (operation.equals("exp")) {
            result = (int) Math.pow(a, b);
        }
        else if (operation.equals("rem")) {
            result =  (a%b) ;
        } else {
            System.out.println("Invalid operation");
            return; // exit program
        }

        System.out.println(result);
    }
}
