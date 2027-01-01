import java.util.*;

public class CurrentDateAndTime {
    public static void main(String[] args){
        GregorianCalendar date=new GregorianCalendar();
        int second,min,hour;
        int day,month,year;
        second=date.get(Calendar.SECOND);
        min=date.get(Calendar.MINUTE);
        hour=date.get(Calendar.HOUR);
        day=date.get(Calendar.DAY_OF_MONTH);
        month=date.get(Calendar.MONTH);
        year=date.get(Calendar.YEAR);
        System.out.println("current date is "+day+"/"+month+"/"+year);
        System.out.println("current time is "+hour+":"+min+":"+second);
    }
}
