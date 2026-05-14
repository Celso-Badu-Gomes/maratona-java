package maratonajava.virado.nojiraya.polimorfismo.dominio.tests;

import maratonajava.virado.nojiraya.polimorfismo.dominio.Computador;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Televisao;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Tomate;
import maratonajava.virado.nojiraya.polimorfismo.servico.CalculadoraImposto;

public class Aula90PolimorfismoPt01_ProdutoTests {
	public static void main(String[] args) {
		Computador computador = new Computador("Dell i7", 1621);
		Tomate tomate = new Tomate("Longa vida", 45);
		Televisao tv = new Televisao("TCL 75\"", 8990);
		
		System.out.println("-----------------------------------------");
		CalculadoraImposto.calcularImposto(computador);
		System.out.println("-----------------------------------------");
		CalculadoraImposto.calcularImposto(tomate);
		System.out.println("-----------------------------------------");
		CalculadoraImposto.calcularImposto(tv);
		System.out.println("-----------------------------------------");
		
	}
}
