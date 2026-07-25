public class ordered2 {
    public static void main(String[] args) {
    
        boolean forwardsOrder = true;
        boolean backwardsorder = true;
        boolean isOrdered;
      for (int x = 0; x < args.length-1; x++) {
          int a = Integer.parseInt(args[x]);
          int b = Integer.parseInt(args[x+1]);
            if (a>b){forwardsOrder = false; }
            if (a<b){backwardsorder = false; }
      }
    isOrdered = (forwardsOrder ||backwardsorder);
        

        
        System.out.println( isOrdered);
        
    }
}
