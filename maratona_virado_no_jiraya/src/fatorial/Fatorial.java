package fatorial;

public class Fatorial {
	public static void main(String[] args) {
		int numero = 5;
		long fatorial = 1;

		for (int i = 1; i <= numero; i++) {
			fatorial *= i;
		}
		System.out.println("O fatorial do numero " + numero + " e igual a " + fatorial);
	}
}
