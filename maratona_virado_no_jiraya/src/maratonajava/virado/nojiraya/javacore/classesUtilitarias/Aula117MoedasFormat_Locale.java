package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class Aula117MoedasFormat_Locale {
	public static void main(String[] args) {
		Locale localeBR =  Locale.of("pt", "BR");
		Locale localeJP =  Locale.JAPAN;
		Locale localeIT =  Locale.ITALY;
		NumberFormat[] nfa = new NumberFormat[4];
		
		nfa[0] = NumberFormat.getCurrencyInstance();
		nfa[1] = NumberFormat.getCurrencyInstance(localeJP);
		nfa[2] = NumberFormat.getCurrencyInstance(localeBR);
		nfa[3] = NumberFormat.getCurrencyInstance(localeIT);
		
		double valor = 10_000.2130;
		
		for (NumberFormat numberFormat : nfa) {
			System.out.println(numberFormat.getMaximumFractionDigits());//ver casas decimais apos o 0
			System.out.println(numberFormat.format(valor));
		}
		String valorString = "10.000,21";
		try {
			System.out.println(nfa[0].parse(valorString));
		} catch (ParseException e) {
			// TODO Bloco catch gerado automaticamente
			e.printStackTrace();
		}
	}
}
