package maratonajava.virado.nojiraya.enumeracao.dominio.tests;

import maratonajava.virado.nojiraya.enumeracao.dominio.Cliente;
import maratonajava.virado.nojiraya.enumeracao.dominio.TipoCliente;
import maratonajava.virado.nojiraya.enumeracao.dominio.TipoPagamento;

public class Aula80EnumercaoPt01 {
	public static void main(String[] args) {
		Cliente cliente = new Cliente("Celso",TipoCliente.PESSOA_FISICA,TipoPagamento.DEBITO);
		Cliente cliente1 = new Cliente("Akira", TipoCliente.PESSOA_JURIDICA, TipoPagamento.CREDITO);
		
		System.out.println(cliente);
		System.out.println(cliente1);
		
		System.out.println(TipoPagamento.DEBITO.calcularDesconto(100));
		System.out.println(TipoPagamento.CREDITO.calcularDesconto(100));
		
		TipoCliente tipoCliente = TipoCliente.valueOf("PESSOA_FISICA");
		System.out.println(tipoCliente.getNomeRelatorio());
		TipoCliente tipoCliente2 = TipoCliente.tipoClientePorNomeRelatorio("Pessoa Fisica");
		System.out.println(tipoCliente2);
		
	}
}
