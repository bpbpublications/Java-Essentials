import java.util.Date;
class DateExample {
 public static void main(String[] args) {
 // Creating Date object for current date and time
 Date currentDate = new Date();
 // Display current date and time
 System.out.println("Current Date and Time: " + currentDate);
 // Get milliseconds since epoch
 long milliseconds = currentDate.getTime();
 System.out.println("Milliseconds since 1 Jan 1970: " + milliseconds);
 // Create another Date object using milliseconds
 Date newDate = new Date();
 newDate.setTime(milliseconds);
 // Compare dates
 System.out.println("Dates are equal: " + currentDate.equals(newDate));
 System.out.println("Current date is before newDate: " 
 + currentDate.before(newDate));
 System.out.println("Current date is after newDate: " 
 + currentDate.after(newDate));
    }
}