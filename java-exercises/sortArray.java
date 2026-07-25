import java.util.Arrays;

public class sortArray {
    public static void main(String[] args) {
        int[] a = new int[args.length];
        for( int i = 0; i<args.length; i++){
            a[i] = Integer.parseInt (args[i]);
        }//dont want to deal with errors
        
        //int lowest  = a[0];
        //selectionSort
        int totalSwaps = 0;
        for (int i = 0; i < a.length; i++) {
            int minIndex = i;
            for(int x = i+1; x<a.length;x++ ){
                
                if(a[x] < a[minIndex]){
                    minIndex = x;
                } 
                
            }
            int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
            totalSwaps++;
            System.out.println(Arrays.toString(a));
        }
        
        System.out.println("sorted is: " + Arrays.toString(a) + " it took us " + totalSwaps + " steps to do this.");
        
    }
}
