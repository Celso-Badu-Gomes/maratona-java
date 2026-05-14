package maratonajava.virado.nojiraya.polimorfismo.dominio.tests;

import java.util.ArrayList;
import java.util.List;

import maratonajava.virado.nojiraya.polimorfismo.repositorio.dominio.Repositorio;
import maratonajava.virado.nojiraya.polimorfismo.servico.RepositorioArquivo;

public class Aula94PolimorfismoPt05_ProdutoTests {
	public static void main(String[] args) {
		Repositorio repositorio = new RepositorioArquivo();
		repositorio.salvar();
		
		List<String> list = new ArrayList<String>();
		list.add("Goku");
		list.add( "Vegita");
		list.add("Kuririm");
		System.out.println(list);
		
	}
}
