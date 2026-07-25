public class powers {
    public static void main(String[] args) {

        System.out.println("Powers of 2 between the given range:");

        int min = Integer.parseInt(args[0]);
        int max = Integer.parseInt(args[1]);

        for (int i = min; i <= max; i++) {
            int n = i;

            // check if n is a power of 2
            if (n > 0) {
                while (n % 2 == 0) {
                    n = n / 2;
                }

                if (n == 1) {
                    System.out.println(i);
                }
            }
        }

        System.out.println("Done!");
    }
}
