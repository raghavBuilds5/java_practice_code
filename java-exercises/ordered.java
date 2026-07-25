//1001

public class ordered {
    public static void main(String[] args) {
        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        double c = Double.parseDouble(args[2]);
        
        boolean isOrdered = ((a > b && b > c) || (c > b && b > a));
        
        // if ((a > b && b > c) || (c > b && b > a)) {
        //     boolean isOrdered = true;}
        // else{
        //     boolean isOrdered = false;}
        
        
        System.out.println( isOrdered);
    }
}
