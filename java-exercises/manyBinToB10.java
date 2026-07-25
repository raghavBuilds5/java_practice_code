public class manyBinToB10 {
    public static void main(String[] args) {
        for (int x = 0; x < args.length; x++)
        {
        char[] chars = args[x].toCharArray();
        int total = 0;
            for (int i = chars.length - 1; i >= 0; i--) {
                if (chars[i] == '1') {
                    total = total + (int) Math.pow(2, chars.length - 1 - i);
                }
            }
            System.out.println(total);
        }
        
    }
}
