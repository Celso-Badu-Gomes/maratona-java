package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.util.Locale;
import java.util.ResourceBundle;

public class Aula130ResourceBundle {
	public static void main(String[] args) {
		// System.out.println(Locale.getDefault());

		// jeito mais atual da funcao Locale.
		ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.of("pt", "BR"));

		System.out.println((bundle.getString("hello")));
		System.out.println((bundle.getString("good.morning")));

		// jeito mais antigo da funcao Locale, com new.
		ResourceBundle bundleUs = ResourceBundle.getBundle("messages", new Locale("en", "US"));
		System.out.println((bundleUs.getString("hello")));
		System.out.println((bundleUs.getString("good.morning")));
		
		System.out.println(bundle.getString("hi"));

	}

}
