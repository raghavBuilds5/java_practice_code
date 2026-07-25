{

public class Range01 {
    public static void main(String[] args) {
        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        
        boolean range = (0 < a && a < 1) && (0 < b && b < 1);
        
        System.out.println(range);
    }
}
