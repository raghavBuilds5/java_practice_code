import java.util.Arrays;

public class insertAort {
    public static void main(String[] args) {
        int[] a = new int[args.length];
        int[]sorted= new int[args.length];
        
        for( int i = 0; i<args.length; i++){
            a[i] = Integer.parseInt (args[i]);
        }//dont want to deal with errors
        
        
        
            System.out.println(Arrays.toString(a));
        
        
        System.out.println("sorted is: " + Arrays.toString(a) + " it took us " + totalSwaps + " steps to do this.");
        
    }
}
