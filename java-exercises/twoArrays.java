public class twoArrays {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        
        int[] a  = new String[n];
        for (int i = 0; i<n; i++){
            a[i] = (int)(Math.random() * 100) + 1;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        
        int lowest  = a[0];
        for (int i = 0; i < n; i++) {
            if(a[i] < lowest){
                lowest = a[i];
            }
            
        }
        
        System.out.println(lowest + " is the lowest term");
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += a[i];
            
        }
        double avg = (double) total/n;
        System.out.println(avg + " is the avg");
        int[] b  = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = b[n - 1 - i];
        }
        
    }
}   
