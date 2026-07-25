public class CharString {
    public static void main(String[] args) {

        // Q2: In which way are x and a alike?
        // Both int and char store integer values internally.
        // char is a 16-bit integer holding a Unicode code point.
        // 'z' = 122, 't' = 116, etc.
        // NOTE: x = 't'; would cause a compile error — you need x = (int)'t';
        char a = 'z';
        System.out.println((int) a);   // 122

        int x = (int) 't';
        System.out.println(x);         // 116

        // Q3: What does each print and why?

        System.out.println('b');         // b       — println(char) prints the character
        System.out.println('b' + 'c');   // 197     — chars promote to int: 98+99=197
        System.out.println((char)('a' + 4)); // e   — 97+4=101, cast back to char = 'e'

        // Q4: What does each print and why?
        // Rule: + with a String = concatenation; evaluated left to right

        System.out.println(2 + "bc");        // 2bc  — int+String = concat
        System.out.println(2 + 3 + "bc");    // 5bc  — 2+3=5 first (both ints), then concat
        System.out.println((2+3) + "bc");    // 5bc  — parens force 5 first, then concat
        System.out.println("bc" + (2+3));    // bc5  — parens give 5, String on left = bc5
        System.out.println("bc" + 2 + 3);   // bc23 — "bc"+2="bc2", "bc2"+3="bc23"
    }
}
