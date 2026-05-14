package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Aula115ClassesUtilitariasDataComLocale {
	public static void main(String[] args) {
		//pt-BR
		//forma abaixa obsoleta
		       //Locale locaclyItaly = new Locale("it", "IT");
		       //Locale locaclyCH = new Locale("it", "CH");
		//forma usada atualmente, >java17
		Locale locaclyItaly = Locale.of("it", "IT");
		Locale locaclyCH = Locale.of("it", "CH");
		Locale localeIndia = Locale.of("hi", "IN");
		Locale localeJapao = Locale.of("ja", "JP");
		Locale localeHolanda = Locale.of("nl", "NL");
		
		Calendar c = Calendar.getInstance();
		DateFormat df1 = DateFormat.getDateInstance(DateFormat.FULL, locaclyItaly);
		DateFormat df2 = DateFormat.getDateInstance(DateFormat.FULL, locaclyCH);
		DateFormat df3 = DateFormat.getDateInstance(DateFormat.FULL, localeIndia);
		DateFormat df4 = DateFormat.getDateInstance(DateFormat.FULL, localeJapao);
		DateFormat df5 = DateFormat.getDateInstance(DateFormat.FULL, localeHolanda);
		
		System.out.println("Italia "+df1.format(c.getTime()));
		System.out.println("Suiça "+df2.format(c.getTime()));
		System.out.println("India "+df3.format(c.getTime()));
		System.out.println("Japao "+df4.format(c.getTime()));
		System.out.println("Holanda "+df5.format(c.getTime()));
		
		System.out.println(locaclyItaly.getDisplayCountry(localeJapao));
		System.out.println(locaclyCH.getDisplayCountry());
	}
}
