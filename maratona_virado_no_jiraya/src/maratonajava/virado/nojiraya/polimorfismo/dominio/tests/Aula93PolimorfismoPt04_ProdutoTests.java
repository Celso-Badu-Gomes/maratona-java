package maratonajava.virado.nojiraya.polimorfismo.dominio.tests;

import maratonajava.virado.nojiraya.polimorfismo.dominio.Computador;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Produto;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Tomate;
import maratonajava.virado.nojiraya.polimorfismo.servico.CalculadoraImposto;

public class Aula93PolimorfismoPt04_ProdutoTests {
	public static void main(String[] args) {
		Produto produto = new Computador("Ryzem 26", 3000);
		
		Tomate tomate = new Tomate("ciciliano", 250);
		tomate.setDta_validade("10/10/2026");
		
		System.out.println("---------------------------------");
		CalculadoraImposto.calcularImposto(tomate);
		System.out.println("---------------------------------");
		CalculadoraImposto.calcularImposto(produto);
		System.out.println("---------------------------------");
	
		
	}
}