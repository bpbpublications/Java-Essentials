import java.util.Calendar;
class CalendarExample {
 public static void main(String[] args) {
 // Creating Calendar object
 Calendar cal = Calendar.getInstance();
 // Display complete date and time
 System.out.println("Current Date and Time: " + cal.getTime());
 // Extracting individual date components
 int year = cal.get(Calendar.YEAR);
 int month = cal.get(Calendar.MONTH);        // Month starts from 0
 int day = cal.get(Calendar.DAY_OF_MONTH);
 int hour = cal.get(Calendar.HOUR_OF_DAY);
 int minute = cal.get(Calendar.MINUTE);
 int second = cal.get(Calendar.SECOND);
 System.out.println("Year: " + year);
 System.out.println("Month: " + (month + 1));
 System.out.println("Day: " + day);
 System.out.println("Hour: " + hour);
 System.out.println("Minute: " + minute);
 System.out.println("Second: " + second);
 // Adding days to current date
 cal.add(Calendar.DATE, 5);
 System.out.println("Date after 5 days: " + cal.getTime());
    }
}