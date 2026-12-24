package date_and_time;
import java.time.*;
import java.time.format.*;
public class Format_Time {
public static void main(String[] args) {
		// TODO Auto-generated method stub
	LocalTime time = LocalTime.now();
	DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm:ss a");
	System.out.println(time.format(f));
	}
}
