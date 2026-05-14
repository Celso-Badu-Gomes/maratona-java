package maratonajava.virado.nojiraya.introducao.javacore.sobrecargaMetodos.dominioTests;

import maratonajava.virado.nojiraya.introducao.javacore.sobrecargaMetodos.dominio.Anime;

public class Aula57AnimeTest01 {
	public static void main(String[] args) {
		Anime anime = new Anime();
		
		anime.init("Naruto", "TV", 12, "Ação");
		anime.imprime();
	}
}
