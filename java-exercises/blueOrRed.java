import java.util.Random;

public class blueOrRed {
    public static void main(String[] args) {
        Random r = new Random();

        int people = 100;   // number of people per trial
        int trials = 10000;    // number of simulations

        int blueWins = 0;     // count trials where blue majority
        int redWins = 0;      // count trials where red majority

        for (int t = 0; t < trials; t++) {

            int blue = 0;
            int red = 0;

            // simulate one world
            for (int i = 0; i < people; i++) {
                if (r.nextBoolean()) {
                    blue++;
                } else {
                    red++;
                }
            }

            // check outcome
            if (blue > people / 2) {
                blueWins++;   // everyone survives
            } else {
                redWins++;    // only red survives
            }
        }

        System.out.println("Blue majority (everyone survives): " + blueWins);
        System.out.println("Red majority (only red survives): " + redWins);
        
        System.out.println("Blue survivor% " + (double)blueWins*100/trials);
        System.out.println("Red survivor% " + (double)redWins*100/trials);
    }
}
