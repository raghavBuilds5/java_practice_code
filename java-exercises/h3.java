public class h3 {
    public static void main(String[] args) {
        
        //System.out.println("Hello "+ args[0] + " " +  args[1] + " " + args[2]+ ", how are you?");
        System.out.print("Hello ");
        for (int i = 0; i < args.length; i++)
        {
                System.out.print(" "+ args[i]);
        }
        
        System.out.print(", how are you?");
        for (int i = args.length-1 ; i >= 0; i--)
        {
                System.out.print(" "+ args[i]);
        }
        
        System.out.print(", how are you?");
    }
    
}
