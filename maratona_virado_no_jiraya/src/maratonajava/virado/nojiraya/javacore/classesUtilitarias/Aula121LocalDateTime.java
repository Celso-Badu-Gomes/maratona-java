package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Aula121LocalDateTime {
	public static void main(String[] args) {
		LocalDateTime localDateTime = LocalDateTime.now();
		LocalDate date = LocalDate.parse("2026-04-23");
		LocalTime time = LocalTime.parse("12:38:00");
		
		System.out.println(localDateTime);
		System.out.println(date);
		System.out.println(time);
		
		LocalDateTime ldt1 = date.atTime(time);
		LocalDateTime ldt2 = time.atDate(date);
		
		System.out.println(ldt1);
		System.out.println(ldt2);
		
	}
}
