package maratonajava.virado.nojiraya.polimorfismo.servico;

import maratonajava.virado.nojiraya.polimorfismo.repositorio.dominio.Repositorio;

public class RepositorioMemoria implements Repositorio{
	
	@Override
	public void salvar() {
		System.out.println("Salvando em memoria.");
	}
}
