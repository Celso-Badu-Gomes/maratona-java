package maratonajava.virado.nojiraya.polimorfismo.dominio.tests;

import maratonajava.virado.nojiraya.polimorfismo.dominio.Computador;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Produto;

public class Aula91PolimorfismoPt02_ProdutoTests {
	public static void main(String[] args) {
		Produto produto = new Computador("Ryzem 26", 100);
		
		System.out.println(produto.getNome());
		System.out.println(produto.getValor());
		System.out.println(produto.calcularImposto());
	}
}
