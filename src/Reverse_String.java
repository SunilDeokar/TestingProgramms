import java.util.Scanner;

public class Reverse_String {
    public static void main(String[] args) {
        //Scanner reverse=new Scanner(System.in);
        //System.out.println("Enter the String");
        String a = "Hello Sunil";
        String new1= new StringBuilder(a).reverse().toString();
        System.out.println(new1);
        //System.out.println(reverseString("Sunil Deokar"));
        for (int i = a.length()-1; i >= 0; i--) {
            System.out.print(a.charAt(i));
        }
    }
    public static String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}
