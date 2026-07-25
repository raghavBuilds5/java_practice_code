import java.util.Random;
import java.util.Arrays;
public class bogoSort {
    public static void main(String[] args) {
        int[] arr = new int[args.length];
        
        for( int i = 0; i<args.length; i++){
            arr[i] = Integer.parseInt (args[i]);
        }//dont want to deal with errors
        
        int totalShuffles = 0; 
        while(!sorted(arr)){
            if(almSorted(arr)){
            
                System.out.println(Arrays.toString(arr));
                
            }
            
            shuffleArray(arr);
            totalShuffles++;
        }
        System.out.println("sorted is :" + Arrays.toString(arr)+ " it took us " + totalShuffles+ " trials to do this.");
        
    }
    static void shuffleArray(int[] ar)
    {
        Random rnd = new Random();
        for (int i = ar.length - 1; i > 0; i--)
        {
          int index = rnd.nextInt(i + 1);
          // Simple swap
          int a = ar[index];
          ar[index] = ar[i];
          ar[i] = a;
        }
    }
    static boolean sorted(int[] ar){
        for(int i =0; i< ar.length-1; i++){
            if( ar[i] > ar[i+1]){
                return false;}
            
        }
        return true;
    }
    
    static boolean almSorted(int[]ar){
        int n = 0;
        for(int i =0; i< ar.length-1; i++)
            {
                if( ar[i] > ar[i+1])
                {
                    n++;}
            
            }
        
        if(n <= 1){
            return true;
        }
        else{
            return false;
        }
    }
}
