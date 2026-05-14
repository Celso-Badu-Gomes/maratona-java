package maratonajava.virado.nojiraya.javacore.String;

import java.util.Scanner;

public class Aula109ClassesUtilitariasPt02String {
	public static void main(String[] args) {
		String nome = "Luffy";
		String numeros = "12345";
		
		System.out.println(nome.charAt(4));
		System.out.println(nome.length());
		System.out.println(nome.replace("f", "l"));
		System.out.println(nome.toLowerCase());
		System.out.println(nome.toUpperCase());
		System.out.println(numeros.length());
		System.out.println(numeros.substring(0, 4));
		System.out.println(nome.trim());
		
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Digite uma frase: ");
		String frase = s.nextLine().toUpperCase();
		
		System.out.println(frase);
		s.close();
	}
}
