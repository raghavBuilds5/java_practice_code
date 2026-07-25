public class allEqual2 {
    public static void main(String[] args) {
        int first = Integer.parseInt(args[0]);

   for (int i = 1; i < args.length; i++) {
            int current = Integer.parseInt(args[i]);
            if (current != first) {
                System.out.println("Not Equal");
                return;
            }
        }
        System.out.println("Is Equal");
                    
                    
            
        
        
        
        
        
    }
    
    
}
