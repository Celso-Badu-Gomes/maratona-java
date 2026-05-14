package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.time.LocalTime;
import java.time.temporal.ChronoField;

public class Aula120LocalTime {
	public static void main(String[] args) {
		LocalTime time = LocalTime.of(23, 23, 56);
		LocalTime now = LocalTime.now();
		System.out.println(time);
		System.out.println(now);
		System.out.println(time.getHour());
		System.out.println(time.getMinute());
		System.out.println(time.getSecond());
		System.out.println(time.get(ChronoField.HOUR_OF_DAY));
		System.out.println(LocalTime.MIN);//pegando o fim do dia
		System.out.println(LocalTime.MAX);//pegando o inicio do dia
		//muitas coisas podems er feitos aqui...
	}

}
