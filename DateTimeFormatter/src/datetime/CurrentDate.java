package datetime;
import java.util.*;
import java.time.*;
import java.time.format.*;

public class CurrentDate {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MMMM-yyyy");//MM-12,MMM-Dec,MMMM-December
		System.out.println(date.format(f));
	}

}
