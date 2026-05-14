package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.metodos.Estudante;
import maratonajava.virado.nojiraya.introducao.javacore.metodos.ImpressoraEstudante;

public class Aula49MetodosPt6TipoReferenciaTest{
	public static void main(String[] args) {
		Estudante estudante = new Estudante();
		Estudante estudante1 = new Estudante();
		ImpressoraEstudante impressora = new ImpressoraEstudante()
;		
		estudante.nome = "Celso";
		estudante.idade = 25;
		estudante.sexo = 'M';
		
		estudante1.nome = "Tiaga";
		estudante1.idade = 18;
		estudante1.sexo = 'F';
		
		impressora.imprime(estudante);
		impressora.imprime(estudante1);
	}
}
