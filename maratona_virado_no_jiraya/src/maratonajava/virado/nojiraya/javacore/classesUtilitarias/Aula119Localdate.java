package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoField;
import java.util.Calendar;
import java.util.Date;

public class Aula119Localdate {
	public static void main(String[] args) {
		System.out.println(new Date());
		System.out.println(Calendar.getInstance());
		System.out.println(Month.JANUARY.getValue());
		
		LocalDate date = LocalDate.of(2026, Month.APRIL, 16);
		LocalDate agora = LocalDate.now();
		
		System.out.println(date.getDayOfMonth());
		System.out.println(date.getDayOfYear());
		System.out.println(date.getYear());
		System.out.println(date.getDayOfWeek());
		System.out.println(date.getMonthValue());
		System.out.println(date.lengthOfMonth());//saber dias do mes
		System.out.println(date.lengthOfYear());//saber dias do ano
		System.out.println(date.isLeapYear());//saber se o ano e bissesto
		System.out.println(date.get(ChronoField.YEAR_OF_ERA));//outras utilidades
		System.out.println(date.get(ChronoField.DAY_OF_MONTH));
		System.out.println(date);
		agora.plusDays(2);//classe imutavel, nao tem adicionar, d-m|a nas datas
		System.out.println(agora);
	}
}
