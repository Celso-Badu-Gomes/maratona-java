package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class Aula116Pt02NumberFormat {
	public static void main(String[] args) {
		
		//Locale localeDefault = Locale.getDefault();
		Locale localeBR =  Locale.of("pt", "BR");
		Locale localeJP =  Locale.JAPAN;
		Locale localeIT =  Locale.ITALIAN;
		NumberFormat[] nfa = new NumberFormat[4];
		
		nfa[0] = NumberFormat.getInstance();
		nfa[1] = NumberFormat.getInstance(localeJP);
		nfa[2] = NumberFormat.getInstance(localeBR);
		nfa[3] = NumberFormat.getInstance(localeIT);
		
		double valor = 10_000.2130;
		
		for (NumberFormat numberFormat : nfa) {
			System.out.println(numberFormat.getMaximumFractionDigits());//ver casas decimais apos o 0
			numberFormat.setMaximumFractionDigits(2);//mudando qtd de casa decimais apos o 0
			System.out.println(numberFormat.format(valor));
		}
		String valorString = "1000_2130";
		try {
			System.out.println(nfa[0].parse(valorString));
		} catch (ParseException e) {
			// TODO Bloco catch gerado automaticamente
			e.printStackTrace();
		}
		
	}
}
