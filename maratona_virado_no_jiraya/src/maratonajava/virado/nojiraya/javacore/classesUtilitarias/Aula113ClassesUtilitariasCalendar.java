package maratonajava.virado.nojiraya.javacore.classesUtilitarias;


import java.util.Calendar;
import java.util.Date;

public class Aula113ClassesUtilitariasCalendar {
	public static void main(String[] args) {
		Calendar c = Calendar.getInstance();
		if(c.getFirstDayOfWeek() == Calendar.SUNDAY) {
			System.out.println("Domingo e o primeiro dia da semana");
		}
		System.out.println(c.get(Calendar.DAY_OF_WEEK));
		System.out.println(c.get(Calendar.DAY_OF_MONTH));
		System.out.println(c.get(Calendar.DAY_OF_YEAR));
		System.out.println(c.get(Calendar.DAY_OF_WEEK_IN_MONTH));
		Date date = c.getTime();
		
		System.out.println(date);

 	}
}
