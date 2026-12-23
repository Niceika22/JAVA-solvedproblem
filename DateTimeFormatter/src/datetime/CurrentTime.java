package datetime;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class CurrentTime {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(time.format(f));
		

	}

}
