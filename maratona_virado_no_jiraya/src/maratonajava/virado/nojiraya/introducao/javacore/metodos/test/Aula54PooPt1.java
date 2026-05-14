package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.dominio.Pessoa;

public class Aula54PooPt1 {
	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		
		pessoa.setNome("Astronilda");
		//pessoa.nome = "Astronilda";
		pessoa.setIdade(32);
		//pessoa.idade = 32;
		
		//pessoa.imprime();
		System.out.println(pessoa.getNome());
		System.out.println(pessoa.getIdade());
	}
}
