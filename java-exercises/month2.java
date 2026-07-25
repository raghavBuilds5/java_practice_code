public class month2 {
    public static void main(String[] args) {
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        String name = args[0];

        for (int i = 0; i < months.length; i++) {
            if (months[i].equals(name)) {
                System.out.println(i + 1);
            }
        }
    }
}
