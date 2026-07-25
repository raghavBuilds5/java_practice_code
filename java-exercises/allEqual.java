public class allEqual {
    public static void main(String[] args) {
        int a = Integer.parseInt (args[0]);
        int b = Integer.parseInt (args[1]);
        int c = Integer.parseInt (args[2]);
        
        boolean isEqual = (a == b && b == c);
        if (isEqual){System.out.println("Is Equal");}
        else{System.out.println("Not Equal");}
    }
}
