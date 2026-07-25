import java.util.Random;

public class FamilySim {
    public static void main(String[] args) {
        Random r = new Random();

        int trials = 10000;
        int total = 0;

        for (int i = 0; i < trials; i++) {
            boolean boy = false;
            boolean girl = false;
            int count = 0;

            while (!boy || !girl) {
                if (r.nextBoolean()) boy = true;
                else girl = true;

                count++;
            }

            total += count;
        }

        System.out.println("Average children: " + (double) total / trials);
    }
}
