package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;


public class Aula125ChronoUnit {
	public static void main(String[] args) {
		LocalDateTime niver = LocalDateTime.of(1992, Month.AUGUST, 6, 12, 0, 0);
		LocalDateTime now = LocalDateTime.now();
		
		System.out.println("Voçê tem "+ChronoUnit.DAYS.between(niver, now)+" Dias");
		System.out.println("Voçê tem "+ChronoUnit.MONTHS.between(niver, now)+" meses");
		System.out.println("Voçê tem "+ChronoUnit.YEARS.between(niver, now)+" anos");
	}
}
