public class leap3year {
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            int year = Integer.parseInt(args[i]);
            boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            System.out.println(isLeapYear);
        }
    }
}
