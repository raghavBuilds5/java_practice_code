public class RandomNumber
    public static void main(String[] args)
    {
        int n = Integer.parseInt(args[0]);
        int random = (int)(Math.random() * n);
        System.out.println("N: " + n);
        System.out.println("Random number (0 to " + (n - 1) + "): " + random);
    }
}
