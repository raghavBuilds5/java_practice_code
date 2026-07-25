{

public class oneBinaryToB10 {
    public static void main(String[] args) {
        int total = 0;
        char[] chars = args[0].toCharArray();
        for (int i = chars.length - 1; i >= 0; i--) {
            if (chars[i] == '1') {
                total = total + (int) Math.pow(2, chars.length - 1 - i);
            }
        }
        System.out.println(total);
    }
}
