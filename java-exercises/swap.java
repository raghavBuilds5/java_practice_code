public class swap
    public static void main(String[] args)
    {
     int a = Integer.parseInt(args[0]);
     int b = Integer.parseInt(args[1]);
     int temp = 0; 
     printAll(a,b,temp);
     
     temp = a;
     printAll(a,b,temp);
     a = b; 
     printAll(a,b,temp);
     b = temp; 
     printAll(a,b,temp);
     temp = 0;
     
     
        
    }
     
    public static void printAll(int a, int b, int temp){
     System.out.println(a + " " + b + " " + temp);
        
    }
    
    
    
}
