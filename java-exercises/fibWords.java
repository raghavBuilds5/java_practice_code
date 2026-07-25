public class fibWords {
    public static void main(String[] args) {
        String a = args[0];
        String b = args[1];
        
        System.out.println(a);
        System.out.println(b);
        for (int i = 2; i<10; i++){
            String temp = a+b;
            
            System.out.println(temp);
            a = b;
            b = temp; 
            
            
        }
    }
}
