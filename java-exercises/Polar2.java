public class Polar2 {
    public static void main(String[] args) {
        int r = Integer.parseInt(args[0]);
        double theta = Double.parseDouble(args[2]);
        double radTheta = Math.toRadians(theta);
        
        double x = r* Math.cos(radTheta);
        double y = r* Math.sin(radTheta);
        
         System.out.println("polar (" + r + "," + theta + ") -> cartesian (" + x + "," + y + ")");
        
    }
}
