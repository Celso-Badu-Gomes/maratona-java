package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Jogador;

public class Aula64AssociacaoPt01 {
	public static void main(String[] args) {
		Jogador jogador = new Jogador("Pele");
		Jogador jogador1 = new Jogador("Cafu");
		Jogador jogador2 = new Jogador("Romario");
		Jogador[] jogadores = {jogador, jogador1, jogador2};
		
		for (Jogador j : jogadores) {
			j.imprime();
		}
	}
}
