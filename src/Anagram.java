import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String a = "listens";
        String b = "slienttt";

        if (a.length() != b.length()) {
            System.out.println("Not Anagram Length");
            return;

        } else {
            char[] a1 = a.toLowerCase().toCharArray();
            char[] b1 = b.toLowerCase().toCharArray();

            Arrays.sort(a1);
            Arrays.sort(b1);

            if (Arrays.equals(a1, b1)) {
                System.out.println("Anagram");
            } else {
                System.out.println("NOT Anagram");
            }
        }
    }
}