package maratonajava.virado.nojiraya.polimorfismo.servico;

import maratonajava.virado.nojiraya.polimorfismo.repositorio.dominio.Repositorio;

public class RepositorioBancoDeDados implements Repositorio{
	
	@Override
	public void salvar() {
		System.out.println("Salvando em um banco de dados.");
	}

}
