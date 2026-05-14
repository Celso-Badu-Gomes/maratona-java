package maratonajava.virado.nojiraya.introducao.javacore.blocoInicializacao.tests;

import maratonajava.virado.nojiraya.introducao.javacore.blocoInicializacao.Anime;

public class Aula60Anime {
	public static void main(String[] args) {
		Anime anime = new Anime();
		
		for (int episodio : anime.getEpisodios()) {
			System.out.print(episodio + " ");
		}
	}
}
