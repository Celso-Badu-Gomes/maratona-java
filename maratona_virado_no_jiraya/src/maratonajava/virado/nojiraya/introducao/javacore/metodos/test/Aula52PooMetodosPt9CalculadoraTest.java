package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.metodos.Calculadora;

public class Aula52PooMetodosPt9CalculadoraTest {
	public static void main(String[] args) {
		Calculadora calculadora = new Calculadora();
			
		int [] numeros = {10,2,3,4,5};
		calculadora.somaArrey(numeros);
		
		calculadora.somaVarargs(1,2,3,4);
	}
}
