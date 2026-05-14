package maratonajava.virado.nojiraya.introducao.javacore.heranca.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.heranca.dominio.Endereco;
import maratonajava.virado.nojiraya.introducao.javacore.heranca.dominio.Funcionario;
import maratonajava.virado.nojiraya.introducao.javacore.heranca.dominio.Pessoa;

public class Aula71Pt01 {
	public static void main(String[] args) {
		Endereco endereco = new Endereco();
		
		endereco.setRua("Rua 3");
		endereco.setCep("012345678");
		
		Pessoa pessoa = new Pessoa("Badu Gomes");
		
		System.out.println("---PESOA---");
		//pessoa.setNome();
		pessoa.setCpf("123456789");
		pessoa.setEndereco(endereco);
		pessoa.imprime();
		
		Funcionario funcionario = new Funcionario("Goku");
		
		System.out.println("--------------------");
		System.out.println("---FUNCIONARIO---");
		//funcionario.setNome();
		funcionario.setCpf("123456789");
		funcionario.setEndereco(endereco);
		funcionario.setSalario(1621);
		funcionario.imprime();
		funcionario.relatorioPagamento();
		
	}
}
