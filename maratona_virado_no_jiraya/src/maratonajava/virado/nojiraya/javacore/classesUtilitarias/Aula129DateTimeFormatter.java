package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Aula129DateTimeFormatter {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		
		String s1 = date.format(DateTimeFormatter.BASIC_ISO_DATE);
		String s2 = date.format(DateTimeFormatter.ISO_DATE);
		String s3 = date.format(DateTimeFormatter.ISO_LOCAL_DATE);
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
		LocalDate parse1 = LocalDate.parse("20260519", DateTimeFormatter.BASIC_ISO_DATE);
		LocalDate parse2 = LocalDate.parse("2026-05-19+04:00", DateTimeFormatter.ISO_DATE);
		LocalDate parse3 = LocalDate.parse("2026-05-19", DateTimeFormatter.ISO_LOCAL_DATE);
		System.out.println(parse1);
		System.out.println(parse2);
		System.out.println(parse3);
		
		LocalDateTime now = LocalDateTime.now();
		String s4 = now.format(DateTimeFormatter.ISO_DATE_TIME);
		System.out.println(s4);
		LocalDateTime parse4 = LocalDateTime.parse("2026-05-19T13:09:50.2678188");
		System.out.println(parse4);
		
		//brasil(dd/MM/yyyy)	
		DateTimeFormatter formatterBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formatBR = LocalDate.now().format(formatterBR);
		System.out.println(formatBR);
		LocalDate parseBR =  LocalDate.parse("19/05/2026", formatterBR);
		System.out.println(parseBR);//serve para os outros formatos tbm
		//USA(MM/dd/yyyy)
		DateTimeFormatter formatterUSA = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formatUSA = LocalDate.now().format(formatterUSA);
		System.out.println(formatUSA);
		//Japão(yyyy/MM/dd)
		DateTimeFormatter formatterJapao = DateTimeFormatter.ofPattern("yyyy/MM/dd");
		String formatJapao = LocalDate.now().format(formatterJapao);
		System.out.println(formatJapao);
		System.out.println(formatJapao);
	}
}
