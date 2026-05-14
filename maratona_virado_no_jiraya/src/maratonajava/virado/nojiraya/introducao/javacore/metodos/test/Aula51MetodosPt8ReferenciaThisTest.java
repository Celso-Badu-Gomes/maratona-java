package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.metodos.Estudante;

public class Aula51MetodosPt8ReferenciaThisTest {
	public static void main(String[] args) {
		Estudante estudante = new Estudante();
		Estudante estudante1 = new Estudante();
;		
		estudante.nome = "Celso";
		estudante.idade = 25;
		estudante.sexo = 'M';
		
		estudante1.nome = "Tiaga";
		estudante1.idade = 18;
		estudante1.sexo = 'F';
		
		estudante.imprime();
		System.out.println("*******************");
		estudante1.imprime();
		
		
	}
}
