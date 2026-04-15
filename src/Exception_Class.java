import java.util.Scanner;

class myException extends Exception{

    @Override
    public String toString() {
        return super.toString() +"Im toString()";
    }

    @Override
    public String getMessage() {
        return super.getMessage()+"Im get msg";
    }
}

public class Exception_Class {
    public static void main(String[] args) {
        myException me= new myException();
        int a;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        if(a<9){
            try {
                throw new myException();
            }
            catch (Exception e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                System.out.println(e);
            }
        }

    }
}
