public class swapTheNumber {
    static int a=30;
    static int b=50;

    public static void main(String[] args) {
        System.out.println("Before swapping the numbers ="+a+" "+b);

        //with 3rd variable
//        int t=a; //t=30
//        int a=b; //a=50
//         b=t;    //b=30;

        //with operator
//        a=a+b;
//        b=a-b;
//        a=a-b;

        //with another operator
        a=a*b;
        b=a/b;
        a=a/b;
       // b=a+b-(a=b);

        System.out.println("After swapping the numbers ="+a+" "+b);
        }

}
