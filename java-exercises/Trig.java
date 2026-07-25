{

public class Trig {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Trig <angle_in_degrees>");
            return;
        }

        double degrees = Double.parseDouble(args[0]);
        double radians = Math.toRadians(degrees);

        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        double tan = Math.tan(radians);


        double asin = Math.toDegrees(Math.asin(sin));
        double acos = Math.toDegrees(Math.acos(cos));
        double atan = Math.toDegrees(Math.atan(tan));

        double unitCircle = sin * sin + cos * cos;
        
        boolean sanity = ((unitCircle -1.0)==0);
        

        System.out.println("Angle (degrees): " + degrees);
        System.out.println("sin: " + sin);
        System.out.println("cos: " + cos);
        System.out.println("tan: " + tan);
        System.out.println("asin: " + asin);
        System.out.println("acos: " + acos);
        System.out.println("atan: " + atan);
        System.out.println("the calcs are " + sanity);
        
        
        
       
    }
}
