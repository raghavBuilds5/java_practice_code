public class leapYear {
    public static void main(String[] args) {
        
        for (int i = 0; i< args.length; i++)
        {
            int year = Integer.parseInt(args[i]);
            if (year % 400 ==0){
                System.out.println(year + " is a leap-year");
            }
            else if (year % 100 == 0){
                System.out.println(year + " is  NOT a leap-year");
            }
            else if(year % 4 == 0){
                        System.out.println(year + " is a leap-year");
            }
            else {System.out.println(year + " is  NOT a leap-year");}
        }
    }
}
