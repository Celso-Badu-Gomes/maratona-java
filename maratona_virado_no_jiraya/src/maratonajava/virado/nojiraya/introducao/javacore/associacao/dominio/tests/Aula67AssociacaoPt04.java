package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Jogador;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Time;

public class Aula67AssociacaoPt04 {
	public static void main(String[] args) {
		Jogador jogador = new Jogador("Cafu");
		Jogador jogador1 = new Jogador("Romario");
		Time time = new Time ("Brasil");
		Jogador[] jogadores = {jogador, jogador1};
		
		jogador.setTime(time);
		//jogador1.setTime(time);
		time.setJogadores(jogadores);
		
		System.out.println("----Jogador----");
		jogador.imprime();
		System.out.println("----Time----");
		time.imprime();
	}
}
