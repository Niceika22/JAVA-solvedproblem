package datetime;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class currentDateAndTimeTogether {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		DateTimeFormatter g=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(date.format(f)+" "+time.format(g));
		

	}

}
