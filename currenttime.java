package datetimeformatter;
import java.time.*;
import java.time.format.*;


public class currenttime {
	public static void main(String[] args) {
	LocalTime time=LocalTime.now();
	DateTimeFormatter f=DateTimeFormatter.ofPattern("HH:mm:ss");
	System.out.println(time.format(f));

}
}
