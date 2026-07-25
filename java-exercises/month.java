// char[] chars = args[0].toCharArray();
//         int total = 0;
//         for (int i = chars.length - 1; i >= 0; i--) {
//             if (chars[i] == '1') {
//                 total = total + (int) Math.pow(2, chars.length - 1 - i);
//             }
//         }
//         System.out.println(total);


public class month {
    public static void main(String[] args) {
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        int num = Integer.parseInt(args[0]);
        System.out.println(months[num - 1]);
    }
}
