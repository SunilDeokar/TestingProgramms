import java.util.Scanner;

public class Excercise1 {
    public static void main(String[] args) {
        int[] marks =new int[3];
        marks[0]=10;
        marks[1]=20;
        marks[2]=30;
        int i=5;
        while(i<5){
            try {
                Scanner sc = new Scanner(System.in);
                int index = sc.nextInt();
                System.out.println(marks[index]);
               // i++;
            }
            catch (Exception e){
                System.out.println("Invalid index");
                i++;
            }
            if(i>=5){
                System.out.println("Error");
            }
        }
    }

}
