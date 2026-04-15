package test;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

class A{
    int i=10;
    public void abcd(){
        System.out.println("abcd");
    }
}
class B extends A{
    int i=20;

    public void abcd(){
        super.abcd();
        System.out.println("xyz");
        System.out.println(super.i);
    }
}
public class Testing {
    public static void main(String[] args) {
        B a=new B();

      //  System.out.println(a.i);
        a.abcd();
//        Date d=new Date();
//        System.out.println(d);
//        SimpleDateFormat dt=new SimpleDateFormat("yyyy.MM.dd G 'at' HH:mm:ss z");
//        System.out.println(dt.format(d));
//        Calendar cal=Calendar.getInstance();
//        System.out.println(dt.format(cal.getTime()));
//        System.out.println(cal.get(Calendar.HOUR_OF_DAY));
//        System.out.println(cal.get(Calendar.DAY_OF_WEEK_IN_MONTH));
//        System.out.println(cal.get(Calendar.MINUTE));
//        System.out.println(cal.hashCode());

        }
        }

