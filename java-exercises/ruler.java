public class ruler {
    public static void main(String[] args) {
        for (int i = 1; i <= 16; i++) {
            int length;

            if (i % 16 == 0) {
                length = 8;   // full inch
            } else if (i % 8 == 0) {
                length = 6;   // 1/2 inch
            } else if (i % 4 == 0) {
                length = 4;   // 1/4 inch
            } else if (i % 2 == 0) {
                length = 3;   // 1/8 inch
            } else {
                length = 2;   // 1/16 inch
            }

            // print the tick
            for (int j = 0; j < length; j++) {
                System.out.print("-");
            }

            System.out.println(); // next line
        }
    }
}
