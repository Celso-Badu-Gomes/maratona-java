package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Jogador;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Time;

public class Aula65AssociacaoPt02 {
	public static void main(String[] args) {
		Jogador jogador = new Jogador("CR7");
		Time time = new Time("Real Madrid");
		
		
		jogador.setTime(time);
		jogador.imprime();
	}
}
