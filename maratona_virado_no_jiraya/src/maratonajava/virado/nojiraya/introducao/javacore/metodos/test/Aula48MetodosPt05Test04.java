package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.metodos.Calculadora;

public class Aula48MetodosPt05Test04 {
	public static void main(String[] args) {
		Calculadora calculadora = new Calculadora();
		
		int num1 = 1;
		int num2 = 2;
		
		calculadora.alteraDoisNumeros(num1, num2);
		System.out.println("Dentro da Aula48MetodosPt05Test04");
		System.out.println(num1);
		System.out.println(num2);
	}

}
