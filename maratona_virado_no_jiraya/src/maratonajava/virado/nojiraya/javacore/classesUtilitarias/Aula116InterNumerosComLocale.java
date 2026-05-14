package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.util.Locale;

public class Aula116InterNumerosComLocale {
	public static void main(String[] args) {
		System.out.println(Locale.getDefault());
		String[] isoContries = Locale.getISOCountries();
		String[] isoLanguages = Locale.getISOLanguages();
		
		for (String isoLanguage: isoLanguages) {
			System.out.print(isoLanguage+" ");
		}
		System.out.println();
		for (String isoCoutry : isoContries) {
			System.out.print(isoCoutry+" ");
		}
	}
}
