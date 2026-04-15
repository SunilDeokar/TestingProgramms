import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;

public class Date_Time {
    public static void main(String[] args) {
       // Date d=new Date();
//        System.out.println(d.getTime());
//        System.out.println(d);
//        System.out.println(d.getDate());
//        System.out.println(d.getYear()+1900);
//        System.out.println(d.getSeconds());
//        System.out.println(d.getHours());
//        Calendar c=Calendar.getInstance();
//        System.out.println(c.getTimeZone());
//        System.out.println(c.getCalendarType());
//        System.out.println(c.get(Calendar.HOUR_OF_DAY));
//        System.out.println(c.get(Calendar.DAY_OF_MONTH));
        LocalDateTime dt=LocalDateTime.now();
        System.out.println(dt);
    }
}
