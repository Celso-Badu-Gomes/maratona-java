package maratonajava.virado.nojiraya.polimorfismo.servico;

import maratonajava.virado.nojiraya.polimorfismo.dominio.Produto;
import maratonajava.virado.nojiraya.polimorfismo.dominio.Tomate;

public class CalculadoraImposto {
	
	public static void calcularImposto(Produto produto) {
		System.out.println("Relatorio de imposto.");
		double imposto = produto.calcularImposto();
		System.out.println("Produto: "+produto.getNome());
		System.out.printf("Preço: R$:.%.2f\n",produto.getValor());
		System.out.printf("Imposto a ser pago: R$:.%.2f\n",imposto);
		
		if(produto instanceof Tomate) {
			Tomate tomate =(Tomate) produto;
			System.out.println("Data de validade: "+tomate.getDta_validade());
		}
	}
}

