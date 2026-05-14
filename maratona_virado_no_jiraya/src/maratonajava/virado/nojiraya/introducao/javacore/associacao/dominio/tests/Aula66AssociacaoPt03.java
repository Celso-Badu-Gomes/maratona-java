package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Escola;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Professor;

public class Aula66AssociacaoPt03 {
	public static void main(String[] args) {
		Professor professor1 = new Professor("Jiraya");
		Professor professor2 = new Professor("Naruto");
		Professor[] professores = {professor1, professor2};
 		Escola escola = new Escola("Claudenor Rodrigues", professores);
		
		escola.imprime();
	}
}
